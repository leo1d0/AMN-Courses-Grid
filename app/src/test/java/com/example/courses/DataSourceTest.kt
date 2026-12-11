package com.example.courses

import com.example.courses.data.DataSource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DataSourceTest {
    @Test
    fun hayCatorceTemas() = assertEquals(14, DataSource.topics.size)

    @Test
    fun todosLosTemasTienenCursos() =
        assertTrue(DataSource.topics.all { it.availableCourses > 0 })

    @Test
    fun designEsElTemaConMasCursos() =
        assertEquals(R.string.design, DataSource.topics.maxBy { it.availableCourses }.name)
}
