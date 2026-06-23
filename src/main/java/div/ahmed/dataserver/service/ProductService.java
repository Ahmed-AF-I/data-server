package div.ahmed.dataserver.service;

import div.ahmed.dataserver.dto.ProductRequestDTO;
import div.ahmed.dataserver.dto.ProductResponseDTO;
import div.ahmed.dataserver.entity.Product;
import div.ahmed.dataserver.mapper.ProductMapper;
import div.ahmed.dataserver.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Transactional
    public ProductResponseDTO createProduct(
            ProductRequestDTO dto
    ){
        Product product = productMapper.toEntity(dto);
        Product savedProduct = productRepository.save(product);
        return productMapper.toResponseDTO(savedProduct);
    }

    public List<ProductResponseDTO> getAllProducts(){
        return productRepository.findAll().stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

    public ProductResponseDTO getProductById(Long id){
        Product product =  productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return productMapper.toResponseDTO(product);
    }

    @Transactional
    public ProductResponseDTO updateProduct(
            Long id,
            ProductRequestDTO dto
    ){
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productMapper.updateEntityFromDto(dto, existingProduct);

        return productMapper.toResponseDTO(existingProduct);
    }

    @Transactional
    public void deleteProduct(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        productRepository.deleteById(id);
    }


}
