package com.lites.ecommerce_ali.features.commerce.data.model.categories

import com.google.gson.annotations.SerializedName

data class CategoriesResponse(

	@field:SerializedName("metadata")
	val metadata: Metadata? = null,

	@field:SerializedName("data")
	val data: List<CategoryModel?>? = null,

	@field:SerializedName("results")
	val results: Int? = null
)