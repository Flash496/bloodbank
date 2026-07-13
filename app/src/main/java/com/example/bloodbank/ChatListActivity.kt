package com.example.bloodbank

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bloodbank.adapter.ChatListAdapter
import com.example.bloodbank.databinding.ActivityChatListBinding
import com.example.bloodbank.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ChatListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatListBinding
    private val db = FirebaseFirestore.getInstance()
    private val currentUserId = FirebaseAuth.getInstance().currentUser?.uid ?: ""
    private val chatUsers = mutableListOf<User>()
    private lateinit var adapter: ChatListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.chatListToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.chatListToolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()
        loadChats()
    }

    private fun setupRecyclerView() {
        adapter = ChatListAdapter(chatUsers) { user ->
            val intent = Intent(this, ChatActivity::class.java).apply {
                putExtra("receiverId", user.uid)
                putExtra("receiverName", user.name)
            }
            startActivity(intent)
        }
        binding.rvChatList.layoutManager = LinearLayoutManager(this)
        binding.rvChatList.adapter = adapter
    }

    private fun loadChats() {
        // This is a simplified logic: fetch all users you've sent messages to or received from.
        // In a production app, we would store a 'conversations' collection.
        db.collection("chats")
            .get()
            .addOnSuccessListener { documents ->
                val userIds = mutableSetOf<String>()
                for (doc in documents) {
                    val id = doc.id
                    if (id.contains(currentUserId)) {
                        val otherId = id.replace(currentUserId, "").replace("_", "")
                        userIds.add(otherId)
                    }
                }
                
                if (userIds.isNotEmpty()) {
                    db.collection("users").whereIn("uid", userIds.toList()).get()
                        .addOnSuccessListener { userDocs ->
                            chatUsers.clear()
                            for (userDoc in userDocs) {
                                val user = userDoc.toObject(User::class.java)
                                chatUsers.add(user)
                            }
                            adapter.notifyDataSetChanged()
                        }
                }
            }
    }
}
