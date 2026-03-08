package com.jacknic.android.management.data.model

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class ProductTest {

    @Test
    fun testProductCreation() {
        val product = Product(
            id = "123",
            name = "Test Product",
            price = 99.99,
            image = "test-image.png"
        )

        assertEquals("123", product.id)
        assertEquals("Test Product", product.name)
        assertEquals(99.99, product.price, 0.001)
        assertEquals("test-image.png", product.image)
    }

    @Test
    fun testProductWithNullImage() {
        val product = Product(
            id = "456",
            name = "Product without image",
            price = 19.99,
            image = null
        )

        assertEquals("456", product.id)
        assertEquals("Product without image", product.name)
        assertEquals(19.99, product.price, 0.001)
        assertNull(product.image)
    }

    @Test
    fun testProductEquality() {
        val product1 = Product(
            id = "789",
            name = "Same Product",
            price = 59.99,
            image = "same.png"
        )

        val product2 = Product(
            id = "789",
            name = "Same Product",
            price = 59.99,
            image = "same.png"
        )

        assertEquals(product1, product2)
        assertEquals(product1.hashCode(), product2.hashCode())
    }

    @Test
    fun testProductInequality() {
        val product1 = Product(
            id = "101",
            name = "Product 1",
            price = 10.99,
            image = "image1.png"
        )

        val product2 = Product(
            id = "102",
            name = "Product 2",
            price = 20.99,
            image = "image2.png"
        )

        assertNotEquals(product1, product2)
    }

    @Test
    fun testProductCopy() {
        val original = Product(
            id = "202",
            name = "Original Product",
            price = 79.99,
            image = "original.png"
        )

        val copied = original.copy(
            name = "Copied Product",
            price = 89.99
        )

        assertEquals(original.id, copied.id)
        assertEquals("Copied Product", copied.name)
        assertEquals(89.99, copied.price, 0.001)
        assertEquals(original.image, copied.image)
    }

    @Test
    fun testProductWithZeroPrice() {
        val product = Product(
            id = "303",
            name = "Free Product",
            price = 0.0,
            image = "free.png"
        )

        assertEquals("303", product.id)
        assertEquals("Free Product", product.name)
        assertEquals(0.0, product.price, 0.001)
        assertEquals("free.png", product.image)
    }

    @Test
    fun testProductWithNegativePrice() {
        val product = Product(
            id = "404",
            name = "Discount Product",
            price = -10.99,
            image = "discount.png"
        )

        assertEquals(-10.99, product.price, 0.001)
    }
}
