package org.example.controller

import org.example.model.Cart
import org.example.model.CartItem
import org.example.service.CartService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.math.BigDecimal

data class AddItemRequest(val productId: Long, val quantity: Int = 1)

@RestController
@RequestMapping("/api/carts")
class CartController(private val cartService: CartService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(): Cart = cartService.create()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): Cart = cartService.findById(id)

    @PostMapping("/{id}/items")
    @ResponseStatus(HttpStatus.CREATED)
    fun addItem(@PathVariable id: Long, @RequestBody request: AddItemRequest): CartItem =
        cartService.addItem(id, request.productId, request.quantity)

    @DeleteMapping("/{id}/items/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun removeItem(@PathVariable id: Long, @PathVariable itemId: Long) =
        cartService.removeItem(id, itemId)

    @GetMapping("/{id}/total")
    fun getTotal(@PathVariable id: Long): Map<String, BigDecimal> =
        mapOf("total" to cartService.getTotal(id))

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = cartService.delete(id)
}
