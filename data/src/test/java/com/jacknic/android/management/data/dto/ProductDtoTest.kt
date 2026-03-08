package com.jacknic.android.management.data.dto

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class ProductDtoTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun testProductDtoCreation() {
        val productDto = ProductDto(
            name = "Test Product",
            price = 99.99,
            image = "test-image.png",
            id = "123"
        )

        assertEquals("Test Product", productDto.name)
        assertEquals(99.99, productDto.price, 0.001)
        assertEquals("test-image.png", productDto.image)
        assertEquals("123", productDto.id)
    }

    @Test
    fun testProductDtoWithDefaultId() {
        val productDto = ProductDto(
            name = "Test Product",
            price = 49.99,
            image = null
        )

        assertEquals("", productDto.id)
        assertNull(productDto.image)
    }

    @Test
    fun testProductDtoWithNullImage() {
        val productDto = ProductDto(
            name = "Product without image",
            price = 19.99,
            image = null,
            id = "456"
        )

        assertEquals("Product without image", productDto.name)
        assertEquals(19.99, productDto.price, 0.001)
        assertNull(productDto.image)
        assertEquals("456", productDto.id)
    }

    @Test
    fun testProductDtoSerialization() {
        val productDto = ProductDto(
            name = "Serialized Product",
            price = 29.99,
            image = "image.png",
            id = "789"
        )

        val jsonString = json.encodeToString(productDto)

        assertTrue(jsonString.contains("Serialized Product"))
        assertTrue(jsonString.contains("29.99"))
        assertTrue(jsonString.contains("image.png"))
        assertTrue(jsonString.contains("789"))
    }

    @Test
    fun testProductDtoDeserialization() {
        val jsonString = """
            {"name":"Deserialized Product","price":39.99,"image":"test.jpg","id":"101"}
        """.trimIndent()

        val productDto = json.decodeFromString<ProductDto>(jsonString)

        assertEquals("Deserialized Product", productDto.name)
        assertEquals(39.99, productDto.price, 0.001)
        assertEquals("test.jpg", productDto.image)
        assertEquals("101", productDto.id)
    }

    @Test
    fun testProductDtoEquality() {
        val productDto1 = ProductDto(
            name = "Same Product",
            price = 59.99,
            image = "same.png",
            id = "202"
        )

        val productDto2 = ProductDto(
            name = "Same Product",
            price = 59.99,
            image = "same.png",
            id = "202"
        )

        assertEquals(productDto1, productDto2)
    }

    @Test
    fun testProductDtoCopy() {
        val original = ProductDto(
            name = "Original Product",
            price = 79.99,
            image = "original.png",
            id = "303"
        )

        val copied = original.copy(name = "Copied Product")

        assertEquals("Copied Product", copied.name)
        assertEquals(original.price, copied.price, 0.001)
        assertEquals(original.image, copied.image)
        assertEquals(original.id, copied.id)
    }
}
