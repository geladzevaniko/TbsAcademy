package com.example.projecttemplate.screen.messages

import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projecttemplate.databinding.FragmentMessagesBinding
import com.example.projecttemplate.screen.base_fragment.BaseFragment
import com.example.projecttemplate.screen.messages.adpter.MessageAdapter
import com.example.projecttemplate.view_model.MessageViewModel
import kotlinx.coroutines.launch


class MessagesFragment : BaseFragment<FragmentMessagesBinding>(
    bindingInflater = FragmentMessagesBinding::inflate) {

    private val viewModel: MessageViewModel by viewModels()
    private val adapter: MessageAdapter by lazy { MessageAdapter() }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
    }

    override fun bind() {
        drawMessageItems()
        listeners()
    }

    override fun listeners() {
        senMessage()
    }

    private fun drawMessageItems() = with(binding){
        messageRecycler.layoutManager = LinearLayoutManager(requireContext())
        messageRecycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.messagesList.collect { list ->
                adapter.submitList(list)
            }
        }
    }

    private fun senMessage() = with(binding){
        btnSendMessage.setOnClickListener {
            val message = etMessage.text.toString()
            if(message.isNotEmpty()){
                viewModel.addMessageInList(message, viewModel.messagesList.value.size)
                etMessage.setText("")
            }
        }
    }
}