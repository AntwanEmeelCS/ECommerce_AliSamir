package com.lites.ecommerce_ali.features.commerce.data.datasource

import com.lites.ecommerce_ali.features.commerce.data.model.brands.BrandsResponse
import com.lites.ecommerce_ali.features.commerce.data.model.categories.CategoriesResponse

interface CommerceDataSource {
    suspend fun fetchCategories(): CategoriesResponse;
    suspend fun fetchBrands(): BrandsResponse;
}