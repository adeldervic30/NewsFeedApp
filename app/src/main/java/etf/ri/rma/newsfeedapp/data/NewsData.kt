package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem
import java.util.UUID


object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(
            NewsItem(
                uuid = "fc273e37-21b1-4d98-8547-75a9815f25e5",
                title = "England vs West Indies: England drop three chances in second ODI",
                snippet = "It's never been that female players are not worthy to play at night - Mauresmo. Video, 00:02:35It's never been that female players are not worthy to play at nig...",
                imageUrl = "https://ichef.bbci.co.uk/ace/standard/1024/cpsprodpb/5a92/live/0bc1ba40-3edf-11f0-835b-310c7b938e84.jpg",
                category = "sports",
                isFeatured = false,
                source = "bbc.co.uk",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "4c293f4f-89b3-4a1a-aa69-d72c8cc27a0f",
                title = "Champions League final: Two dead in France amid PSG fans celebrations",
                snippet = "PSG fans take to the streets of Paris after their side are crowned Champions League winners with a 5-0 win over Inter Milan. (1:02)...",
                imageUrl = "https://a.espncdn.com/combiner/i?img=%2Fphoto%2F2025%2F0601%2Fr1501034_1296x729_16%2D9.jpg",
                category = "sports",
                isFeatured = false,
                source = "espn.com",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "42e19b9f-604c-4509-9a4b-ce25c07005ea",
                title = "Lachie Stewart: Scottish Commonwealth Games gold medallist dies aged 81",
                snippet = "Scottish distance runner Lachie Stewart has died aged 81.\n\nStewart won 10,000m gold for Scotland at the 1970 Commonwealth Games...",
                imageUrl = "https://ichef.bbci.co.uk/ace/branded_sport/1200/cpsprodpb/472b/live/da4ee990-3edb-11f0-835b-310c7b938e84.jpg",
                category = "sports",
                isFeatured = false,
                source = "bbc.co.uk",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "4c2f42aa-937b-48aa-ac1e-6fc4b48caa3f",
                title = "HOW TO NEGOTIATE CEASEFIRE WHEN YOU HAVEN’T DESTROYED THE ENEMY’S CAPABILITY TO ESCALATE – INDIAN WAR LESSONS FOR THE KREMLIN",
                snippet = "Tomorrow, Monday June 2, the second round of “direct” negotiations between Russian and Ukrainian delegations...",
                imageUrl = "https://johnhelmer.net/wp-content/webpc-passthru.php?src=https://johnhelmer.net/wp-content/uploads/2025/06/3204.jpg&nocache=1",
                category = "politics",
                isFeatured = false,
                source = "johnhelmer.net",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "d2472576-cc41-479d-b13e-7a5559883fae",
                title = "ADB President Announces $10 Billion for India's Urban Infrastructure",
                snippet = "Asian Development Bank (ADB) President Masato Kanda has committed up to USD 10 billion, including third-party capital...",
                imageUrl = "https://www.deccanchronicle.com/h-upload/2025/06/01/1923505-ani-20250601113745.jpg",
                category = "politics",
                isFeatured = false,
                source = "deccanchronicle.com",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "c628e98e-7201-4fda-bc11-f8408aa01fe6",
                title = "England Tour: Mukesh's Strikes Bring India A Back into Game as Lions Slip to 333/5 at Lunch",
                snippet = "Canterbury: Pacer Mukesh Kumar struck three quick blows as India A staged a fine comeback despite Max Holden's eighth first-class hundred...",
                imageUrl = "https://www.deccanchronicle.com/h-upload/2025/06/01/1923506-gbq81pubkaaq9at.jpg",
                category = "politics",
                isFeatured = false,
                source = "deccanchronicle.com",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "0a809d3c-9d0a-4f5b-8370-9dd7596056a2",
                title = "Import Payment Delays in Pakistan as Dollar Shortage Worsens",
                snippet = "Commercial banks across Pakistan are delaying import-related payments by two to three weeks due to a tightening dollar supply...",
                imageUrl = "https://www.techjuice.pk/wp-content/uploads/2025/06/import-payment-delays-in-pakistan-as-dollar-shortage-worsens-techjuice-178203.jpg",
                category = "tech",
                isFeatured = false,
                source = "techjuice.pk",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "5b2c5455-aed7-44d8-9e83-a902c3cc2d0b",
                title = "Dotemu’s CEO on how it makes new games that feel retro",
                snippet = "Dotemu is on a pretty good run. The video game studio has built a niche making new games that feel like retro classics...",
                imageUrl = "https://platform.theverge.com/wp-content/uploads/sites/2/2025/05/ss_2074a43b0e0f5f71629d459352e82524d7b3cb7a.jpg?quality=90&strip=all&crop=0%2C3.4613147178592%2C100%2C93.077370564282&w=1200",
                category = "tech",
                isFeatured = false,
                source = "theverge.com",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "794a1a93-1b52-4b5d-8a0f-dd48020b5c1c",
                title = "Highlights From World's First Humanoid Robot Kickboxing Tournament",
                snippet = "Jesse Orrall (he/him/his) is a Senior Video Producer for CNET. He covers future tech, sustainability and the social impact of innovation...",
                imageUrl = "https://www.cnet.com/a/img/resize/871ddaa875fbe674ad8f042e87c2e7093014565a/hub/2025/05/30/de01c8ee-fece-4887-a66a-26dc791cab1b/s3j2719.jpg?auto=webp&fit=crop&height=675&width=1200",
                category = "tech",
                isFeatured = false,
                source = "cnet.com",
                publishedDate = "01-06-2025"
            ),
            NewsItem(
                uuid = "06d677ea-9ee1-49f6-929b-9288e4c78ada",
                title = "Oats Idli Recipe (Requires No Fermentation)",
                snippet = "If you know of oats, as the undefeated champ of Oats Porridge with milk and fruits (maybe), then think twice! Because here’s a recipe that’s going to change...",
                imageUrl = "https://www.vegrecipesofindia.com/wp-content/uploads/2019/01/oats-idli-recipe-1a.jpg",
                category = "food",
                isFeatured = false,
                source = "vegrecipesofindia.com",
                publishedDate = "31-05-2025"
            )
        )
    }
}
