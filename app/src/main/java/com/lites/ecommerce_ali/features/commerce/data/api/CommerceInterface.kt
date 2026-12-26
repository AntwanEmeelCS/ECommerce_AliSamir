package com.lites.ecommerce_ali.features.commerce.data.api

import com.lites.ecommerce_ali.features.commerce.data.model.categories.CategoriesResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface CommerceInterface {
    //baseUrl: https://ecommerce.routemisr.com
    //async operation
    @GET("/api/v1/categories")
    suspend fun getCategories(): CategoriesResponse

    //use of path attributes
//    @GET("/api/v1/categories/{categoryID}")
//    fun getSpecificCategory(@Path("categoryID") categoryID: String)

    //brands response have the same model
    @GET("/api/v1/brands")
    suspend fun getBrands(): CategoriesResponse

//    @GET("/api/v1/brands/{brandId}")
//    fun getSpecificBrand(@Path("brandId") brandId: String)
}