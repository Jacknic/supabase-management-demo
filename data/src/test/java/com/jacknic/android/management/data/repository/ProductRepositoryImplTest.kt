package com.jacknic.android.management.data.repository

import com.jacknic.android.management.data.model.Product
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class ProductRepositoryImplTest {

    // 由于 Supabase API 的复杂性，这些测试主要验证基本的逻辑
    // 在实际项目中，应该使用集成测试或 FakeRepository 来测试完整的 CRUD 操作

    @Test
    fun testProductCreationForRepository() {
        // Given
        val product = Product(
            id = "123",
            name = "Test Product",
            price = 99.99,
            image = "test.png"
        )

        // Then - 验证产品数据是正确的
        assertEquals("123", product.id)
        assertEquals("Test Product", product.name)
        assertEquals(99.99, product.price, 0.001)
        assertEquals("test.png", product.image)
    }

    @Test
    fun testProductWithNullImage() {
        // Given
        val product = Product(
            id = "456",
            name = "Product without image",
            price = 49.99,
            image = null
        )

        // Then - 验证 null image 被正确处理
        assertEquals("456", product.id)
        assertEquals("Product without image", product.name)
        assertEquals(49.99, product.price, 0.001)
        assertNull(product.image)
    }

    @Test
    fun testProductWithZeroPrice() {
        // Given
        val product = Product(
            id = "789",
            name = "Free Product",
            price = 0.0,
            image = "free.png"
        )

        // Then - 验证零价格产品
        assertEquals(0.0, product.price, 0.001)
    }

    @Test
    fun testProductWithNegativePrice() {
        // Given
        val product = Product(
            id = "101",
            name = "Discount Product",
            price = -10.99,
            image = "discount.png"
        )

        // Then - 验证负价格（折扣场景）
        assertEquals(-10.99, product.price, 0.001)
    }

    @Test
    fun testProductWithEmptyName() {
        // Given
        val product = Product(
            id = "202",
            name = "",
            price = 19.99,
            image = null
        )

        // Then - 验证空名称产品
        assertEquals("", product.name)
        assertEquals("202", product.id)
    }

    @Test
    fun testProductWithSpecialCharacters() {
        // Given
        val product = Product(
            id = "303",
            name = "Product with 特殊字符 & Symbols!",
            price = 29.99,
            image = "special.png"
        )

        // Then - 验证特殊字符被正确处理
        assertEquals("Product with 特殊字符 & Symbols!", product.name)
        assertEquals(29.99, product.price, 0.001)
    }

    @Test
    fun testProductEqualityForRepository() {
        // Given
        val product1 = Product(
            id = "404",
            name = "Same Product",
            price = 59.99,
            image = "same.png"
        )

        val product2 = Product(
            id = "404",
            name = "Same Product",
            price = 59.99,
            image = "same.png"
        )

        // Then - 验证相同产品的相等性
        assertEquals(product1, product2)
        assertEquals(product1.hashCode(), product2.hashCode())
    }

    @Test
    fun testProductCopyForRepository() {
        // Given
        val original = Product(
            id = "505",
            name = "Original Product",
            price = 79.99,
            image = "original.png"
        )

        // When - 复制并修改部分字段
        val copied = original.copy(
            name = "Copied Product",
            price = 89.99
        )

        // Then - 验证复制和修改
        assertEquals(original.id, copied.id)
        assertEquals("Copied Product", copied.name)
        assertEquals(89.99, copied.price, 0.001)
        assertEquals(original.image, copied.image)
    }

    @Test
    fun testProductWithLargePrice() {
        // Given
        val product = Product(
            id = "606",
            name = "Premium Product",
            price = 9999999.99,
            image = "premium.png"
        )

        // Then - 验证大数值价格
        assertEquals(9999999.99, product.price, 0.001)
    }

    @Test
    fun testProductWithVeryLongName() {
        // Given
        val longName = "A".repeat(1000)
        val product = Product(
            id = "707",
            name = longName,
            price = 39.99,
            image = null
        )

        // Then - 验证长名称被正确处理
        assertEquals(1000, product.name.length)
        assertEquals(longName, product.name)
    }
}
