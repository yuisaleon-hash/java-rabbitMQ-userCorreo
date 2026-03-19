package com.example.userservice.service;

import com.example.userservice.messaging.MessagePublisher;
import com.example.userservice.model.EmailNotification;
import com.example.userservice.model.Product;
import com.example.userservice.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;
    private final MessagePublisher messagePublisher;

    public ProductService(ProductRepository productRepository, MessagePublisher messagePublisher) {
        this.productRepository = productRepository;
        this.messagePublisher = messagePublisher;
    }

    @Transactional
    public Product save(Product product) {
        boolean isNew = (product.getId() == null);
        Product saved = productRepository.save(product);

        try {
            EmailNotification notification = isNew
                    ? EmailNotification.forNewProduct(saved)
                    : EmailNotification.forUpdatedProduct(saved);
            messagePublisher.publishEmailNotification(notification);
        } catch (Exception e) {
            logger.error("Failed to send product notification: {}", e.getMessage());
        }

        return saved;
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);

        try {
            EmailNotification notification = EmailNotification.forDeletedProduct(id);
            messagePublisher.publishEmailNotification(notification);
        } catch (Exception e) {
            logger.error("Failed to send product delete notification: {}", e.getMessage());
        }

        logger.info("Product deleted: {}", id);
    }
}