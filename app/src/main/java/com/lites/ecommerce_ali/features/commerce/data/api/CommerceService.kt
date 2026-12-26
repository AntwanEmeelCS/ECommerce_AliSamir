package com.lites.ecommerce_ali.features.commerce.data.api

import com.lites.ecommerce_ali.features.commerce.data.model.brands.BrandsResponse
import com.lites.ecommerce_ali.features.commerce.data.model.categories.CategoriesResponse
import retrofit2.http.GET

interface CommerceService {
    //baseUrl: https://ecommerce.routemisr.com
    //async operation
    //Categories response
    @GET("/api/v1/categories")
    suspend fun getCategories(): CategoriesResponse

    //brands response
    @GET("/api/v1/brands")
    suspend fun getBrands(): BrandsResponse


    //use of path attributes, remember the return type
//    @GET("/api/v1/categories/{categoryID}")
//    fun getSpecificCategory(@Path("categoryID") categoryID: String)

//    @GET("/api/v1/brands/{brandId}")
//    fun getSpecificBrand(@Path("brandId") brandId: String)
}