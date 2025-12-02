package com.kim080.prak7_candra

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.kim080.prak7_candra.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Book Detail"

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")
        val tanggal = intent.getStringExtra("tanggal")

        binding.tvDetailTitle.text = title
        binding.tvDetailOriginalTitle.text = originalTitle
        binding.tvDetailDesc.text = description
        binding.tvDetailPages.text = "page: $pages"
        binding.tvDetailDate.text = "tanggal: $tanggal"

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetailCover)
    }
}