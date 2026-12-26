package com.lites.ecommerce_ali.features.commerce.domain.repo

interface CommerceRepo {
    suspend fun fetchCategories();
    suspend fun fetchBrands();
}