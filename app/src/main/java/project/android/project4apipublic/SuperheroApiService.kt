package project.android.project4apipublic

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface SuperheroApiService {
    @GET("api/{access_token}/{id}")
    fun getSuperhero(
        @Path("access_token") accessToken: String,
        @Path("id") id: String
    ): Call<Superhero>
}