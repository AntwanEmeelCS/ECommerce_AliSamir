package com.lites.ecommerce_ali.features.commerce.data.model.brands

import com.google.gson.annotations.SerializedName

data class BrandsResponse(

    @field:SerializedName("metadata")
	val metadata: Metadata? = null,

    @field:SerializedName("data")
	val data: List<BrandModel?>? = null,

    @field:SerializedName("results")
	val results: Int? = null
)