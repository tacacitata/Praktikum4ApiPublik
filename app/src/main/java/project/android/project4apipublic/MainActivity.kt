package project.android.project4apipublic

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"
    private val BASE_URL = "https://www.superheroapi.com/"
    private val ACCESS_TOKEN = "9e2a8c60eb1eeaf99d94cd9267b8d0c0"
    private val HERO_ID = "56"

    private lateinit var superheroImageView: ImageView
    private lateinit var nameTextView: TextView
    private lateinit var fullNameTextView: TextView
    private lateinit var intelligenceTextView: TextView
    private lateinit var strengthTextView: TextView
    private lateinit var speedTextView: TextView
    private lateinit var durabilityTextView: TextView
    private lateinit var powerTextView: TextView
    private lateinit var combatTextView: TextView
    private lateinit var publisherTextView: TextView
    private lateinit var alignmentTextView: TextView
    private lateinit var firstAppearanceTextView: TextView
    private lateinit var genderTextView: TextView
    private lateinit var raceTextView: TextView
    private lateinit var heightTextView: TextView
    private lateinit var weightTextView: TextView
    private lateinit var eyeColorTextView: TextView
    private lateinit var hairColorTextView: TextView
    private lateinit var occupationTextView: TextView
    private lateinit var baseTextView: TextView
    private lateinit var groupAffiliationTextView: TextView
    private lateinit var relativesTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) {
                v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        superheroImageView = findViewById(R.id.superheroImageView)
        nameTextView = findViewById(R.id.nameTextView)
        fullNameTextView = findViewById(R.id.fullNameTextView)
        intelligenceTextView = findViewById(R.id.intelligenceTextView)
        strengthTextView = findViewById(R.id.strengthTextView)
        speedTextView = findViewById(R.id.speedTextView)
        durabilityTextView = findViewById(R.id.durabilityTextView)
        powerTextView = findViewById(R.id.powerTextView)
        combatTextView = findViewById(R.id.combatTextView)
        publisherTextView = findViewById(R.id.publisherTextView)
        alignmentTextView = findViewById(R.id.alignmentTextView)
        firstAppearanceTextView = findViewById(R.id.firstAppearanceTextView)
        genderTextView = findViewById(R.id.genderTextView)
        raceTextView = findViewById(R.id.raceTextView)
        heightTextView = findViewById(R.id.heightTextView)
        weightTextView = findViewById(R.id.weightTextView)
        eyeColorTextView = findViewById(R.id.eyeColorTextView)
        hairColorTextView = findViewById(R.id.hairColorTextView)
        occupationTextView = findViewById(R.id.occupationTextView)
        baseTextView = findViewById(R.id.baseTextView)
        groupAffiliationTextView = findViewById(R.id.groupAffiliationTextView)
        relativesTextView = findViewById(R.id.relativesTextView)

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(SuperheroApiService::class.java)

        service.getSuperhero(ACCESS_TOKEN, HERO_ID).enqueue(object : Callback<Superhero> {
            override fun onResponse(call: Call<Superhero>, response: Response<Superhero>) {
                if (response.isSuccessful) {
                    val superhero = response.body()
                    superhero?.let {
                        nameTextView.text = it.name
                        fullNameTextView.text = "Full Name: ${it.biography.fullName}"
                        intelligenceTextView.text = "Intelligence: ${it.powerstats.intelligence}"
                        strengthTextView.text = "Strength: ${it.powerstats.strength}"
                        speedTextView.text = "Speed: ${it.powerstats.speed}"
                        durabilityTextView.text = "Durability: ${it.powerstats.durability}"
                        powerTextView.text = "Power: ${it.powerstats.power}"
                        combatTextView.text = "Combat: ${it.powerstats.combat}"
                        publisherTextView.text = "Publisher: ${it.biography.publisher}"
                        alignmentTextView.text = "Alignment: ${it.biography.alignment}"
                        firstAppearanceTextView.text = "First Appearance: ${it.biography.firstAppearance}"
                        genderTextView.text = "Gender: ${it.appearance.gender}"
                        raceTextView.text = "Race: ${it.appearance.race}"
                        heightTextView.text = "Height: ${it.appearance.height.joinToString(" / ")}"
                        weightTextView.text = "Weight: ${it.appearance.weight.joinToString(" / ")}"
                        eyeColorTextView.text = "Eye Color: ${it.appearance.eyeColor}"
                        hairColorTextView.text = "Hair Color: ${it.appearance.hairColor}"
                        occupationTextView.text = "Occupation: ${it.work.occupation}"
                        baseTextView.text = "Base: ${it.work.base}"
                        groupAffiliationTextView.text = "Group Affiliation: ${it.connections.groupAffiliation}"
                        relativesTextView.text = "Relatives: ${it.connections.relatives}"

                        Glide.with(this@MainActivity).load(it.image.url).into(superheroImageView)

                        Log.d(TAG, "Superhero Name: ${it.name}")
                        Log.d(TAG, "Intelligence: ${it.powerstats.intelligence}")
                        Log.d(TAG, "Full Name: ${it.biography.fullName}")
                        Log.d(TAG, "Image URL: ${it.image.url}")
                    }
                } else {
                    Log.e(TAG, "Error: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<Superhero>, t: Throwable) {
                Log.e(TAG, "Failure: ${t.message}")
            }
        })
    }
}

// NIM: 10122199
// Nama: Rucita
// Kelas: PA3