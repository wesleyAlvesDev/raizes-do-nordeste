package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.stock_product.RegisterStockProductInput;
import br.com.raizer_do_nordeste.application.dto.stock_product.StockProductOutput;
import br.com.raizer_do_nordeste.application.dto.stock_product.UpdateStockProductInput;
import br.com.raizer_do_nordeste.application.usecase.StockProductUseCase;
import br.com.raizer_do_nordeste.domain.exception.AlreadyExistsException;
import br.com.raizer_do_nordeste.domain.exception.NotFoundException;
import br.com.raizer_do_nordeste.domain.mapper.StockProductMapper;
import br.com.raizer_do_nordeste.domain.model.StockProduct;
import br.com.raizer_do_nordeste.domain.repository.StockProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockProductService implements StockProductUseCase {

    private final StockProductMapper mapper;
    private final StockProductRepository stockProductRepository;

    @Override
    public StockProductOutput create(RegisterStockProductInput input) {
        stockProductRepository
                .findByProductIdAndUnitId(input.productId(), input.unitId())
                .ifPresent(sp -> {
                    throw new AlreadyExistsException("Produto já existe nessa unidade");
                });

        StockProduct stock = mapper.toDomain(input);

        return mapper.toResponse(stockProductRepository.save(stock));
    }

    @Override
    public Page<StockProductOutput> findAll(Pageable pageable) {
        return stockProductRepository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public StockProductOutput findById(Long id) {
        return stockProductRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new NotFoundException("Estoque não encontrado"));
    }

    @Override
    public Page<StockProductOutput> findByUnitId(Long id, Pageable pageable) {
        return stockProductRepository.findByUnitId(id, pageable)
                .map(mapper::toResponse);
    }

    @Override
    public StockProductOutput update(Long id, UpdateStockProductInput input) {
        StockProduct stock = stockProductRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Estoque não encontrado"));

        if (!stock.getProductId().equals(input.productId()) ||
                !stock.getUnitId().equals(input.unitId())) {

            stockProductRepository
                    .findByProductIdAndUnitId(input.productId(), input.unitId())
                    .ifPresent(sp -> {
                        throw new AlreadyExistsException("Já existe esse produto nessa unidade");
                    });
        }

        stock.setProductId(input.productId());
        stock.setUnitId(input.unitId());
        stock.setPrice(input.price());
        stock.setStock(input.stock());
        stock.setAvailable(input.available());

        return mapper.toResponse(stockProductRepository.save(stock));
    }

    @Override
    public void delete(Long id) {

        if (!stockProductRepository.existsById(id)) {
            throw new NotFoundException("Estoque não encontrada");
        }

        stockProductRepository.deleteById(id);
    }
}
