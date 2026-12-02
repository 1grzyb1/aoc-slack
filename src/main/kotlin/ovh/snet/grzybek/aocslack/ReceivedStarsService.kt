package ovh.snet.grzybek.aocslack

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service

@Service
class ReceivedStarsService(
    private val leaderboardClient: LeaderboardClient,
    private val slackNotifier: SlackNotifier
) {

    // Fetched on the first scheduled run instead of at startup, so an AoC error
    // doesn't crash the app into a restart loop that hammers the API.
    private var leaderBoard: LeaderBoard? = null

    @Scheduled(cron = "\${aoc.slack.stars.cron:0 0/15 * * * ?}")
    fun notifyReceivedStarts() {
        val newLeaderBoard = leaderboardClient.getLeaderBoard()
        leaderBoard?.let { notifySlack(it.findNewStars(newLeaderBoard)) }
        leaderBoard = newLeaderBoard
    }

    fun notifySlack(stars: List<LeaderBoard.Star>) {
        if (stars.isEmpty()) {
            return
        }
        val text = stars.joinToString("\n") { it.getMessage() }
        slackNotifier.sendSlackMessage(text)
    }
}