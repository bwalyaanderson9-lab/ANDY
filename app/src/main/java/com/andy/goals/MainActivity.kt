package com.andy.goals
import android.app.*
import android.content.*
import android.os.*
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class MainActivity : AppCompatActivity() {
    private val PREFS = "andy_goals"
    private lateinit var listView: ListView
    private lateinit var goals: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        listView = findViewById(R.id.listView)
        val editGoal = findViewById<EditText>(R.id.editGoal)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        goals = ArrayList(loadGoals())
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_multiple_choice, goals)
        listView.adapter = adapter
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE

        btnAdd.setOnClickListener {
            val g = editGoal.text.toString().trim()
            if (g.isNotEmpty()) {
                goals.add(g)
                saveGoals()
                adapter.notifyDataSetChanged()
                editGoal.setText("")
                Toast.makeText(this, "Goal added for 2027!", Toast.LENGTH_SHORT).show()
            }
        }
        listView.setOnItemLongClickListener { _, _, pos, _ ->
            goals.removeAt(pos); saveGoals(); adapter.notifyDataSetChanged(); true
        }
        schedule6amReminder()
    }
    private fun saveGoals() {
        getSharedPreferences(PREFS, MODE_PRIVATE).edit().putStringSet("goals", goals.toSet()).apply()
    }
    private fun loadGoals(): Set<String> {
        return getSharedPreferences(PREFS, MODE_PRIVATE).getStringSet("goals", setOf()) ?: setOf()
    }
    private fun schedule6amReminder() {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(this, ReminderReceiver::class.java)
        val pending = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        val cal = Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, 6); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); if (timeInMillis < System.currentTimeMillis()) add(Calendar.DAY_OF_YEAR, 1) }
        alarmManager.setRepeating(AlarmManager.RTC_WAKEUP, cal.timeInMillis, AlarmManager.INTERVAL_DAY, pending)
    }
}
