package div.ahmed.dataserver.security.filter;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitingFilter extends OncePerRequestFilter {

    private final Map<String, Bucket> bucketMap = new ConcurrentHashMap<>();

    private Bucket createBucket(){
        return Bucket
                .builder()
                .addLimit(Bandwidth.builder()
                        .capacity(10)
                        .refillIntervally(5, Duration.ofMinutes(1))
                        .build()
                )
                .build();
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        String path = request.getRequestURI();
        String method = request.getMethod();

        if((("/login").equals(path)
                || ("/register").equals(path)
                || ("/api/v1/auth/login").equals(path))
                && ("POST".equals(method))
        ){
            String ip = request.getRemoteAddr();
            Bucket bucket = bucketMap.computeIfAbsent(ip, _ -> createBucket());

            if(!bucket.tryConsume(1)){
                response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                response.setContentType("text/plain;charset=UTF-8");
                response.getWriter().write("Too Many Requests");
                return;
            }
        }

        filterChain.doFilter(request, response);

    }
}
