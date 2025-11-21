package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.mainRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val sponsoredApps = listOf(
            App("Mech Assemble: Zombie Swarm", "Action", "4.8", "624 MB",
                "https://play-lh.googleusercontent.com/2anpQdZ2VZMk6isYItVsHLCGPvogdBKk4tKZ1LVysz6TeY1EpLgGjkYLGcRdzbdCOZhehBRDDJU-OMwjDErZ"),
            App("MU: Hồng Hoả Đao", "Role Playing", "4.8", "339 MB",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQWoKxW2Al7FtZcgxc7AzqdUBhF2ioNcO5gxg&s"),
            App("War Inc: Rising", "Strategy", "4.9", "231 MB",
                "https://play-lh.googleusercontent.com/TlTT0BS4ndcYvLhxDEuXUci6QDbASrL52sC9VusupxrGqXcwe89uUV6hspns3EWaEQ"),
            App("Asphalt 9: Legends", "Racing", "4.6", "2.5 GB",
                "https://static.wikia.nocookie.net/asphalt/images/e/ef/A9_v1.5_icon.png/revision/latest?cb=20190410200039"),
            App("Call of Duty®: Mobile", "Action", "4.4", "3.1 GB",
                "https://upload.wikimedia.org/wikipedia/vi/0/07/CODM_logo.png"),
            App("Genshin Impact", "Adventure", "4.5", "18 GB",
                "https://static.wikia.nocookie.net/logopedia/images/4/4f/Yuanshen_Icon.png/revision/latest/scale-to-width-down/250?cb=20241230080300"),
            App("Roblox", "Adventure", "4.4", "168 MB",
                "https://upload.wikimedia.org/wikipedia/commons/4/48/Roblox_Logo_2021.png"),
            App("Honor of Kings", "MOBA", "4.7", "1.9 GB",
                "https://play-lh.googleusercontent.com/hEm5NVeEv7UfFJaK8GZdfWe7p3DB_VvYx57qIEHbR0tMV_NToziH0Vbgd6CxLiWF-iURpAe-jsC_UGUDt0diPQ=w240-h480-rw"),
            App("eFootball™ 2025", "Sports", "4.3", "2.8 GB",
                "https://play-lh.googleusercontent.com/koXfW3JR_z4_3KihWWL0k-Xhdc8Ak6kSMFrQFz2FqTULKuiC5L0w_LTTA37LFWYcF98"),
            App("Stumble Guys", "Action", "4.3", "185 MB",
                "https://play-lh.googleusercontent.com/ZCuHVBuEo6qW1IWxj3bOiDekRCpsZIZ4yfyaHWWaKpYrNUK5fyAsVNRF224KhrPbpuZC=s256-rw"),
            App("Brawl Stars", "Action", "4.6", "490 MB",
                "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQExCCkKRywsRIhm-Vzd_hxAUkO_1iWSu1MBA&s")
        )

        // Tự động chia thành từng nhóm 3
        val sponsoredGroups = sponsoredApps.chunked(3)

        val sections = listOf(
            Section(
                title = "Sponsored • Suggested for you",
                type = SectionType.HORIZONTAL_SCROLL,
                apps = emptyList(),
                groups = sponsoredGroups
            ),
            Section(
                "Recommended for you",
                SectionType.HORIZONTAL_SCROLL,
                listOf(
                    App("Suno - AI Music &\nBeat Maker", "Music & Audio", "4.5", "50 MB", "https://play-lh.googleusercontent.com/5UR_1gDasYzAjJYSdx9onJ5FT68TVzxcV6O_FjTS2X_95_qHgexX__mCa_23lUIgWlU"),
                    App("Claude by\nAnthropic", "Productivity", "4.7", "45 MB", "https://play-lh.googleusercontent.com/4S1nfdKsH_1tJodkHrBHimqlCTE6qx6z22zpMyPaMc_Rlr1EdSFDI1I6UEVMnokG5zI"),
                    App("DramaBox -\nShort Drama", "Entertainment", "4.3", "78 MB", "https://play-lh.googleusercontent.com/dYAF42EhNGgGhC7nLHNSZkWs11W5Dv0mRWZBv6IgLDTh3l8eolsjeAVGg-HVHt9YWyA"),
                    App("Pilot - Travel\nAssistant", "Travel", "4.6", "52 MB", "https://play-lh.googleusercontent.com/I-LXgEXnrPtYK2vjhWJTboBDvD1z9UZVV_embK4sq7Z8GVUWZjnFaoLbTZqBY4S3Kr8Z"),
                    App("PhotoRoom -\nBG Remover", "Photo & Video", "4.8", "120 MB", "https://play-lh.googleusercontent.com/0Zb-LP5DFkezAVnX6ez5Op-qbchLdMffqIY9ct9qmmN1cMZlWCEBwK3BLIgKdi-X0Q"),
                    App("Notion - Notes\n& Tasks", "Productivity", "4.6", "95 MB", "https://play-lh.googleusercontent.com/vaxxIC1qaXOd1q1hmL7c66N-Mp4LXuQIuBZGM0dPIbwmyWcJAXbhIIZ8hNBWvar54c_j")
                )
            ),
            Section(
                "Popular games",
                SectionType.HORIZONTAL_SCROLL,
                listOf(
                    App("PUBG Mobile", "Action", "4.2", "750 MB", "https://play-lh.googleusercontent.com/9Q5je4kYh5EVvDLJSp20Vr6fFZB6qWAF0EtXj37o2h8yzD6vuvwa4fph83q7uIHkMQ7O=w240-h480-rw"),
                    App("Mobile Legends", "MOBA", "4.1", "450 MB", "https://play-lh.googleusercontent.com/t1qYs5Ern-dXiip7tUxlNbZQSTWm1wEeWe2-S5ViiIzgg3ccqcYGM0i-KhJ_zVIwd4bk3qqdhGBmy4ZN8nW8"),
                    App("Genshin Impact", "RPG", "4.5", "15 GB", "https://static.wikia.nocookie.net/logopedia/images/4/4f/Yuanshen_Icon.png/revision/latest/scale-to-width-down/250?cb=20241230080300"),
                    App("Free Fire", "Battle Royale", "4.0", "650 MB", "https://play-lh.googleusercontent.com/1wE91ae_1YIJtIjQ1YJz5RhAajxEpF1TfrXGg7tcrKl90MOnF7XdFj71pw_MSQbyhM5PYz-eRdeBFQBzSGrV"),
                    App("Clash of Clans", "Strategy", "4.5", "200 MB", "https://play-lh.googleusercontent.com/sFmWfYbYp_2ea7VRMTnwd3gjIBrPGXHj_d_ab1_k1q1p2OMk4riGMF1vqxdhONOtTYOt_BVpk7a4AYcKU68LNGQ")
                )
            ),
            Section(
                "New & updated apps",
                SectionType.HORIZONTAL_SCROLL,
                listOf(
                    App("Telegram", "Communication", "4.3", "85 MB", "https://play-lh.googleusercontent.com/ZU9cSsyIJZo6Oy7HTHiEPwZg0m2Crep-d5ZrfajqtsH-qgUXSqKpNA2FpPDTn-7qA5Q"),
                    App("Twitter X", "Social", "3.9", "95 MB", "https://play-lh.googleusercontent.com/XyI6Hyz9AFg7E_joVzX2zh6CpWm9B2DG2JuEz5meCFVm4-wTKTnHgqbmg62iFKe4Gzca=w240-h480-rw"),
                    App("Instagram", "Social", "4.1", "150 MB", "https://play-lh.googleusercontent.com/VRMWkE5p3CkWhJs6nv-9ZsLAs1QOg5ob1_3qg-rckwYW7yp1fMrYZqnEFpk0IoVP4LM"),
                    App("WhatsApp", "Communication", "4.4", "65 MB", "https://play-lh.googleusercontent.com/bYtqbOcTYOlgc6gqZ2rwb8lptHuwlNE75zYJu6Bn076-hTmvd96HH-6v7S0YUAAJXoJN"),
                    App("TikTok", "Video", "4.2", "180 MB", "https://play-lh.googleusercontent.com/Ui_-OW6UJI147ySDX9guWWDiCPSq1vtxoC-xG17BU2FpU0Fi6qkWwuLdpddmT9fqrA=w240-h480-rw")
                )
            ),
            Section(
                "Top free apps",
                SectionType.HORIZONTAL_SCROLL,
                listOf(
                    App("YouTube", "Video", "4.3", "120 MB", "https://play-lh.googleusercontent.com/6am0i3walYwNLc08QOOhRJttQENNGkhlKajXSERf3JnPVRQczIyxw2w3DxeMRTOSdsY=w240-h480-rw"),
                    App("Facebook", "Social", "3.8", "140 MB", "https://play-lh.googleusercontent.com/KCMTYuiTrKom4Vyf0G4foetVOwhKWzNbHWumV73IXexAIy5TTgZipL52WTt8ICL-oIo"),
                    App("Messenger", "Communication", "4.0", "110 MB", "https://play-lh.googleusercontent.com/JfQNUnohpuq5IP65WN9C109VjLjDEj2tZYlPtComLznQfGeeoesubOaHGBcpZdXKuHU"),
                    App("Spotify", "Music", "4.5", "95 MB", "https://play-lh.googleusercontent.com/7ghCqs4kKYrQpTECddnejlSeAXgpdiiKlIghuDR869MpF5msXdPsd3gqjC6lstD_NfJkmP0LAUJTty7UACcrLw=w240-h480-rw"),
                    App("Netflix", "Entertainment", "4.4", "105 MB", "https://play-lh.googleusercontent.com/TBRwjS_qfJCSj1m7zZB93FnpJM5fSpMA_wUlFDLxWAb45T9RmwBvQd5cWR5viJJOhkI=w240-h480-rw")
                )
            )
        )

        recyclerView.adapter = SectionAdapter(sections)
    }
}

data class App(
    val name: String,
    val category: String,
    val rating: String,
    val size: String,
    val imageUrl: String
)

data class Section(
    val title: String,
    val type: SectionType,
    val apps: List<App> = emptyList(),
    val groups: List<List<App>> = emptyList()
)

enum class SectionType {
    VERTICAL_LIST,
    HORIZONTAL_SCROLL,
}