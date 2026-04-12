package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.product.ProductOutput;
import br.com.raizer_do_nordeste.application.dto.product.RegisterProductInput;
import br.com.raizer_do_nordeste.application.dto.product.UpdateProductInput;
import br.com.raizer_do_nordeste.application.usecase.ProductUseCase;
import br.com.raizer_do_nordeste.domain.exception.AlreadyExistsException;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.mapper.ProductMapper;
import br.com.raizer_do_nordeste.domain.model.Product;
import br.com.raizer_do_nordeste.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ProductService implements ProductUseCase {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    @Override
    public ProductOutput create(RegisterProductInput input) {
        productRepository.findByCode(input.code())
                .ifPresent(p -> {
                    throw new AlreadyExistsException("Produto com o código " + input.code() +" já existe");
                });

        Product product = productMapper.toDomain(input);

        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public Page<ProductOutput> findAll(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::toResponse);
    }

    @Override
    public ProductOutput findById(Long id) {
        return productMapper.toResponse(
                productRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Produto não encontrada"))
        );
    }

    @Override
    public ProductOutput update(Long id, UpdateProductInput input) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado"));

        if (product.getCode() != input.code()) {
            productRepository.findByCode(input.code())
                    .ifPresent(p -> {
                        throw new AlreadyExistsException("O código " + input.code() + "já está em uso");
                    });
        }

        product = productMapper.toDomain(input);
        product.setId(id);

        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new NotFoundException("Produto não encontrada");
        }

        productRepository.deleteById(id);
    }
}
