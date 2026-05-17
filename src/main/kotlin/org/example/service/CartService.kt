package org.example.service

import org.example.exception.ResourceNotFoundException
import org.example.model.Cart
import org.example.model.CartItem
import org.example.repository.CartItemRepository
import org.example.repository.CartRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
class CartService(
    private val cartRepository: CartRepository,
    private val cartItemRepository: CartItemRepository,
    private val productService: ProductService
) {

    fun create(): Cart = cartRepository.save(Cart())

    fun findById(id: Long): Cart = cartRepository.findById(id)
        .orElseThrow { ResourceNotFoundException("Cart not found with id: $id") }

    @Transactional
    fun addItem(cartId: Long, productId: Long, quantity: Int): CartItem {
        val cart = findById(cartId)
        val product = productService.findById(productId)
        val item = CartItem(product = product, quantity = quantity, cart = cart)
        cart.items.add(item)
        return cartItemRepository.save(item)
    }

    @Transactional
    fun removeItem(cartId: Long, itemId: Long) {
        val cart = findById(cartId)
        val item = cart.items.find { it.id == itemId }
            ?: throw ResourceNotFoundException("Item not found with id: $itemId in cart: $cartId")
        cart.items.remove(item)
        cartItemRepository.delete(item)
    }

    fun getTotal(cartId: Long): BigDecimal {
        val cart = findById(cartId)
        return cart.items.fold(BigDecimal.ZERO) { acc, item ->
            acc + item.product.price * BigDecimal(item.quantity)
        }
    }

    fun delete(id: Long) {
        val cart = findById(id)
        cartRepository.delete(cart)
    }
}
