package com.lites.ecommerce_ali.features.commerce.data.datasource_impl

import com.lites.ecommerce_ali.features.commerce.data.api.CommerceService
import com.lites.ecommerce_ali.features.commerce.data.datasource.CommerceDataSource
import com.lites.ecommerce_ali.features.commerce.data.model.brands.BrandsResponse
import com.lites.ecommerce_ali.features.commerce.data.model.categories.CategoriesResponse

class CommerceApi_DataSourceImp(val commerceService: CommerceService): CommerceDataSource {
    override suspend fun fetchCategories(): CategoriesResponse {
        return commerceService.getCategories();
    }

    override suspend fun fetchBrands(): BrandsResponse {
        return commerceService.getBrands();
    }
}