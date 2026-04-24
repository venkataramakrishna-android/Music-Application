package com.example.musicapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface Apiinterface{

    @Headers("x-rapidapi-key: 325db8a9d4mshe62c34f1ea75f45p19fcbbjsn792b9d840d8b",
        "x-rapidapi-host: deezerdevs-deezer.p.rapidapi.com","Content-Type: application/json")
    @GET("search")
    fun getData(@Query("q") query: String) : Call<mydata>
}

