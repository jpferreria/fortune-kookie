package com.fortunekookie.data

import com.fortunekookie.data.local.FortuneDao
import com.fortunekookie.data.local.FortuneEntity

class FortuneSeeder(private val dao: FortuneDao) {
    suspend fun seedIfEmpty() {
        if (dao.count() > 0) {
            return
        }

        dao.insertAll(defaultFortunes())
    }

    private fun defaultFortunes(): List<FortuneEntity> {
        val messages = listOf(
            "A pleasant surprise is waiting for you.",
            "You will find luck in simple moments.",
            "Today is a great day to begin something new.",
            "A kind word from you changes someone’s day.",
            "Small steps will bring big progress.",
            "Good news arrives when you least expect it.",
            "Your patience is about to pay off.",
            "A fresh idea will unlock a stubborn problem.",
            "You will make a useful new connection soon.",
            "Trust your first instinct this week.",
            "Your creativity is your strongest tool.",
            "Something you lost will be replaced by better.",
            "A thoughtful decision will bring peace.",
            "Your focus turns effort into success.",
            "A challenge now becomes a strength later.",
            "You will receive well-earned recognition.",
            "A short break will renew your energy.",
            "Your next conversation opens a door.",
            "A brave choice leads to a happy result.",
            "Learning something new brings confidence.",
            "A quiet day can still be a productive day.",
            "Your optimism attracts good opportunities.",
            "Someone values your help more than you know.",
            "The answer you need is closer than it seems.",
            "Your consistency is building real momentum.",
            "An old plan is ready for a new attempt.",
            "A small risk may bring a big reward.",
            "Your curiosity will lead to a useful discovery.",
            "A lucky moment comes from preparation.",
            "You will solve a puzzle with calm thinking.",
            "A helpful message arrives at the right time.",
            "Today favors thoughtful action over speed.",
            "A dream you paused is ready to continue.",
            "You are closer to success than you think.",
            "A new habit will improve your days.",
            "A smile you share comes back to you.",
            "Your work today creates tomorrow’s comfort.",
            "An exciting opportunity is forming now.",
            "You will finish what you start.",
            "A clear plan brings strong results.",
            "Good fortune follows prepared minds.",
            "A cheerful attitude invites good outcomes.",
            "You will find exactly what you need.",
            "A surprise meeting will be beneficial.",
            "Your steady effort inspires others.",
            "New knowledge gives you an advantage.",
            "A difficult task becomes easier in steps.",
            "Your confidence grows with every attempt.",
            "The best time to begin is now.",
            "You will be proud of your progress.",
            "A small kindness returns in unexpected ways.",
            "A practical idea will save you time.",
            "You will make peace with a past worry.",
            "A good result is coming from your persistence.",
            "Your perspective is exactly what is needed.",
            "A calm mind reveals the right answer.",
            "Today favors clear communication.",
            "Your next step is the right one.",
            "A useful opportunity appears in plain sight.",
            "You are building something that lasts.",
            "A positive change begins this week.",
            "Your effort is noticed and appreciated.",
            "A meaningful win is on the way.",
            "You will learn from success and failure alike.",
            "A friend will bring valuable advice.",
            "A bold move now becomes a good story later.",
            "Your talent shines brightest under pressure.",
            "An ordinary day can hold extraordinary luck.",
            "You will turn uncertainty into clarity.",
            "A gentle reminder helps you stay on course.",
            "Your good habits are creating great outcomes.",
            "A long-awaited answer is near.",
            "You will discover a better way to do it.",
            "Something simple will make you very happy.",
            "Your discipline is your secret advantage.",
            "A great idea comes from quiet focus.",
            "You will find balance in work and rest.",
            "A thoughtful pause prevents a mistake.",
            "Your confidence encourages those around you.",
            "A pleasant detour leads to good fortune.",
            "You will make steady and certain progress.",
            "A challenge reveals your hidden strength.",
            "Your effort today pays off soon.",
            "A clear boundary creates better harmony.",
            "You will enjoy the rewards of patience.",
            "A new beginning is already underway.",
            "Your kindness is a powerful force.",
            "A simple decision leads to big improvements.",
            "You will receive support at the right time.",
            "A small win today leads to a bigger one tomorrow.",
            "Your determination cannot be stopped.",
            "A timely choice will simplify your week.",
            "You will make a wise and lucky move.",
            "A good routine unlocks great results.",
            "Your future self thanks you for today’s effort.",
            "A new connection brings fresh energy.",
            "You will turn plans into reality.",
            "A bright moment is closer than it looks.",
            "Your hard work opens the next door.",
            "A fortunate break appears after persistence.",
            "You are ready for what comes next."
        )

        return messages.take(100).mapIndexed { index, text ->
            FortuneEntity(id = index + 1, text = text)
        }
    }
}
