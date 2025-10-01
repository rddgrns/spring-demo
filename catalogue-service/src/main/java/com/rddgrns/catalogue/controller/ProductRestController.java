package com.rddgrns.catalogue.controller;

import com.rddgrns.catalogue.entity.Product;
import com.rddgrns.catalogue.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("catalogue-api/products/{productId:\\d+}")
public class ProductRestController {

   private final ProductService productService;

   private final MessageSource messageSource;

   @ModelAttribute("product")
   public Product getProduct(@PathVariable("productId") int productId) {
      return this.productService.findProduct(productId)
              .orElseThrow(() -> new NoSuchElementException("catalogue.errors.product"));
   }


   @GetMapping
   public Product findProduct(@ModelAttribute("product") Product product) {
      return product;
   }

   @PatchMapping
   public ResponseEntity<?> updateProduct(@PathVariable("productId") int productId,
                                                @Valid @RequestBody Product payload,
                                                BindingResult bindingResult, Locale locale) {
      if(bindingResult.hasErrors()) {
         ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                 this.messageSource.getMessage("errors.400.title", new Object[0],
                         "errors.400.title", locale));

         problemDetail.setProperty("errors", bindingResult.getAllErrors().stream()
                 .map(ObjectError::getDefaultMessage)
                 .toList());

         return ResponseEntity.badRequest().body(problemDetail);
      } else {
         this.productService.updateProduct(productId, payload.getTitle(), payload.getDetails());
         return ResponseEntity.noContent().build();
      }
   }

   @DeleteMapping
   public ResponseEntity<?> deleteProduct(@PathVariable("productId") int productId) {
      this.productService.deleteProduct(productId);
      return ResponseEntity.noContent().build();
   }

   @ExceptionHandler(NoSuchElementException.class)
   public ResponseEntity<ProblemDetail> handleNoSuchElementException(NoSuchElementException exception,
                                                                     Locale locale) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body(ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                      this.messageSource.getMessage(exception.getMessage(), new Object[0],
                              exception.getMessage(), locale)));
   }

}
