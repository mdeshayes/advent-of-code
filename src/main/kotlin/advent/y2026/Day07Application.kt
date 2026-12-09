package advent.y2026

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.GL20
import com.badlogic.gdx.graphics.glutils.ShapeRenderer

const val CELL_SIZE = 0.1f

class Day07Application(private val day07: Day07) : ApplicationAdapter() {

    private lateinit var shapeRenderer: ShapeRenderer
    override fun create() {
        shapeRenderer = ShapeRenderer()
    }

    override fun render() {
        Gdx.gl.glClearColor(0f, 0f, 0f, 1f)
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT)
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled)
        val findDependencies = day07.findDependencies("MFPM").toMutableSet()
        val minX = day07.instructions.filter { it.coordinates != null }.minOf { it.coordinates!!.x }
        val minY = day07.instructions.filter { it.coordinates != null }.minOf { it.coordinates!!.y }
        val maxX = day07.instructions.filter { it.coordinates != null }.maxOf { it.coordinates!!.x }
        val maxY = day07.instructions.filter { it.coordinates != null }.maxOf { it.coordinates!!.y }
        day07.instructions.forEach {
            val dependency = findDependencies.singleOrNull { d -> d.first == it.name }
            if (it.coordinates != null) {
                if (it.name == "SHOVEL") {
                    shapeRenderer.color = Color.YELLOW
                } else if (dependency != null) {
                    if (dependency.second < 2) {
                        shapeRenderer.color = Color.RED
                    } else if (dependency.second < 5) {
                        shapeRenderer.color = Color.ORANGE
                    } else if (dependency.second < 10) {
                        shapeRenderer.color = Color.YELLOW
                    } else {
                        shapeRenderer.color = Color.PURPLE
                    }
                } else {
                    val variables = it.getVariables()
                    val isUseful =
                        day07.instructions.any { instruction -> variables.contains(instruction.name) && instruction.coordinates != null }
                    if (isUseful) {
                        shapeRenderer.color = Color.BLUE
                    } else {
                        shapeRenderer.color = Color.GREEN
                    }
                }
                shapeRenderer.rect(
                    (it.coordinates!!.x - minX + 1000) * CELL_SIZE,
                    (it.coordinates!!.y - minY + 1000) * CELL_SIZE,
                    2f,
                    2f
                )
            }
        }
        shapeRenderer.end()
    }

    override fun dispose() {
        shapeRenderer.dispose()
    }


}