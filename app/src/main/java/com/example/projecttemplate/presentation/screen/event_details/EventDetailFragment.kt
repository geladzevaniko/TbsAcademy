package com.example.projecttemplate.presentation.screen.event_details


import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.projecttemplate.databinding.FragmentEventDetailBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.screen.home.model.event.EventModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EventDetailFragment : BaseFragment<FragmentEventDetailBinding>(
    bindingInflater = FragmentEventDetailBinding::inflate) {

    private val args: EventDetailFragmentArgs by navArgs()
    private val viewModel: EventDetailViewModel by viewModels()

    override fun bind() {
        listeners()
        observes()
        loadEventDetails()
    }

    override fun listeners() {
        navigateBack()
    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            state.event?.let {
                setUpDetailsPage(state.event)
            }
        }
    }

    private fun loadEventDetails(){
        viewModel.onEvent(EventDetailEvent.LoadEventDetails(args.eventId))
    }

    private fun setUpDetailsPage(event: EventModel) = with(binding){
        tvEventTitle.text = event.title
        tvStartTime.text = event.startsAt
        tvEndTime.text = event.endsAt
        tvLocation.text = event.location
        tvAboutEventInfo.text = event.description
        tvRegisteredQuantity.text = event.totalRegistered.toString()
        tvLeftSpotQuantity.text = event.spotsLeft.toString()
        tvData.text = event.month.plus("-").plus(event.day).plus("-").plus(event.year)
    }

    private fun navigateBack(){
        binding.imgBackButton.setOnClickListener {
            findNavController().popBackStack()
        }
    }

}