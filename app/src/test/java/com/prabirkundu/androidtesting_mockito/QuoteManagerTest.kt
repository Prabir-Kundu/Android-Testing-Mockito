package com.prabirkundu.androidtesting_mockito

import android.content.Context
import android.content.res.AssetManager
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.manipulation.Ordering
import org.mockito.ArgumentMatchers.anyString
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.doReturn

class QuoteManagerTest {
    @Mock
    lateinit var context: Context

    @Mock
    lateinit var assetManager: AssetManager

    @Before
    fun setUp(){
        MockitoAnnotations.openMocks(this)
    }

    @Test
    fun test(){
        val testStream = QuoteManagerTest::class.java.getResourceAsStream("/quotes.json")
        doReturn(assetManager).`when`(context).assets
        Mockito.`when`(context.assets.open(anyString())).thenReturn(testStream)

        val sut = QuoteManager()
        sut.populateQuoteFromAssets(context,"")
        val quote = sut.getCurrentQuote()
        Assert.assertEquals("Your heart is the size of an ocean. Go find yourself in its hidden depths.",quote.quote)
    }
}