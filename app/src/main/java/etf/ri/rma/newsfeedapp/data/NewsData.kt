package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem
import java.util.UUID

object NewsData {
    fun getAllNews(): List<NewsItem> {
        return listOf(

            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Politički lideri postigli dogovor o reformama",
                snippet = "Nakon višemjesečnih pregovora, stranke postigle sporazum...",
                imageUrl = null,
                category = "Politika",
                isFeatured = true,
                source = "Dnevni Avaz",
                publishedDate = "2025-04-13"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Usvojen novi zakon o javnim nabavkama",
                snippet = "Parlament BiH usvojio dugo očekivane izmjene zakona...",
                imageUrl = null,
                category = "Politika",
                isFeatured = false,
                source = "Klix.ba",
                publishedDate = "2025-04-14"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Vlada RS najavila nove infrastrukturne projekte",
                snippet = "Milionske investicije planirane u narednoj godini...",
                imageUrl = null,
                category = "Politika",
                isFeatured = false,
                source = "RTRS",
                publishedDate = "2025-04-15"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Održana debata o ustavnim promjenama",
                snippet = "Stručnjaci i političari raspravljali o mogućim izmjenama Ustava...",
                imageUrl = null,
                category = "Politika",
                isFeatured = true,
                source = "BHRT",
                publishedDate = "2025-04-16"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "EU pojačava prisustvo u BiH",
                snippet = "Nova misija podrške demokratiji i reformama...",
                imageUrl = null,
                category = "Politika",
                isFeatured = false,
                source = "N1",
                publishedDate = "2025-04-17"
            ),

            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Atletičarka iz BiH oborila rekord",
                snippet = "Fantastičan nastup na međunarodnom mitingu...",
                imageUrl = null,
                category = "Sport",
                isFeatured = true,
                source = "Sport.ba",
                publishedDate = "2025-04-25"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Trener smijenjen nakon serije poraza",
                snippet = "Novi strateg najavljen za naredno kolo...",
                imageUrl = null,
                category = "Sport",
                isFeatured = false,
                source = "Reprezentacija.ba",
                publishedDate = "2025-04-26"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Bokserski meč privukao hiljade gledalaca",
                snippet = "Spektakularan okršaj dva šampiona...",
                imageUrl = null,
                category = "Sport",
                isFeatured = false,
                source = "Ring.ba",
                publishedDate = "2025-04-27"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "BiH tim na e-sport prvenstvu",
                snippet = "Mlada ekipa predstavlja državu u CS:GO takmičenju...",
                imageUrl = null,
                category = "Sport",
                isFeatured = true,
                source = "E-sport.ba",
                publishedDate = "2025-04-28"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Teniski turnir donosi nova iznenađenja",
                snippet = "Mladi talenti briljiraju na terenima...",
                imageUrl = null,
                category = "Sport",
                isFeatured = false,
                source = "TenisInfo",
                publishedDate = "2025-04-29"
            ),

            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "BiH istraživači razvili novi test za dijabetes",
                snippet = "Rano otkrivanje pomoću jednostavne analize krvi...",
                imageUrl = null,
                category = "Nauka/Tehnologija",
                isFeatured = true,
                source = "Nauka.ba",
                publishedDate = "2025-04-17"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Domaći startap lansira aplikaciju za učenje jezika",
                snippet = "Inovativna platforma koristi AI za personalizovano učenje...",
                imageUrl = null,
                category = "Nauka/Tehnologija",
                isFeatured = false,
                source = "Tech.ba",
                publishedDate = "2025-04-18"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Otkriven novi način skladištenja energije",
                snippet = "Naučnici razvili baterije koje traju duže i pune se brže...",
                imageUrl = null,
                category = "Nauka/Tehnologija",
                isFeatured = true,
                source = "Balkan Science",
                publishedDate = "2025-04-19"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Bosanskohercegovački naučnik nagrađen u EU",
                snippet = "Dobitnik prestižne nagrade za istraživanje u oblasti genetike...",
                imageUrl = null,
                category = "Nauka/Tehnologija",
                isFeatured = false,
                source = "Index.ba",
                publishedDate = "2025-04-20"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Roboti asistenti testirani u sarajevskim bolnicama",
                snippet = "Nova tehnologija olakšava rad medicinskom osoblju...",
                imageUrl = null,
                category = "Nauka/Tehnologija",
                isFeatured = true,
                source = "Znanost.ba",
                publishedDate = "2025-04-21"
            ),


            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Nova kampanja za mentalno zdravlje",
                snippet = "Vlada pokreće inicijativu za mlade...",
                imageUrl = null,
                category = "Zdravlje",
                isFeatured = true,
                source = "Zdravlje.ba",
                publishedDate = "2025-04-15"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Proljetne alergije u porastu",
                snippet = "Ljekari savjetuju kako se zaštititi...",
                imageUrl = null,
                category = "Zdravlje",
                isFeatured = false,
                source = "Buka",
                publishedDate = "2025-04-16"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Vakcinacija djece ponovo u fokusu",
                snippet = "Povećan broj roditelja odlučuje se za vakcine...",
                imageUrl = null,
                category = "Zdravlje",
                isFeatured = false,
                source = "Klix",
                publishedDate = "2025-04-17"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Besplatni pregledi za građane",
                snippet = "Akcija organizovana u više gradova...",
                imageUrl = null,
                category = "Zdravlje",
                isFeatured = true,
                source = "Oslobođenje",
                publishedDate = "2025-04-18"
            ),
            NewsItem(
                id = UUID.randomUUID().toString(),
                title = "Zdravstveni sistem suočen s izazovima",
                snippet = "Nedostatak osoblja u bolnicama sve veći...",
                imageUrl = null,
                category = "Zdravlje",
                isFeatured = false,
                source = "Avaz",
                publishedDate = "2025-04-19"
            ),

            )
    }
}
