package com.example.projecttemplate.presentation.screen.my_events

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import com.example.projecttemplate.R
import com.example.projecttemplate.databinding.FragmentMyEventsBinding
import com.example.projecttemplate.presentation.common.BaseFragment
import com.example.projecttemplate.presentation.extension.collectFlow
import com.example.projecttemplate.presentation.extension.hide
import com.example.projecttemplate.presentation.screen.my_events.calendar.DayViewContainer
import com.example.projecttemplate.presentation.screen.my_events.calendar.MonthHeaderContainer
import com.example.projecttemplate.presentation.util.parseServerDate
import com.kizitonwose.calendar.core.CalendarDay
import com.kizitonwose.calendar.core.CalendarMonth
import com.kizitonwose.calendar.core.DayPosition
import com.kizitonwose.calendar.view.MonthDayBinder
import com.kizitonwose.calendar.view.MonthHeaderFooterBinder
import dagger.hilt.android.AndroidEntryPoint
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth


@AndroidEntryPoint
class MyEventsFragment : BaseFragment<FragmentMyEventsBinding>(
    bindingInflater = FragmentMyEventsBinding::inflate) {

    private val viewModel: MyEventsViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(MyEventsEvent.GetEventsDate)
        observes()
    }

    override fun observes() {
        collectFlow(viewModel.state){state ->
            setUpCalendar(state.eventsDateList)
        }
    }

    private fun setUpCalendar(eventsDataList : List<String>) = with(binding) {
        val currentMonth = YearMonth.now()
        val startMonth = currentMonth.minusMonths(12)
        val endMonth = currentMonth.plusMonths(12)
        val dataList = eventsDataList.map { parseServerDate(it) }

        calendarView.setup(
            startMonth,
            endMonth,
            DayOfWeek.SUNDAY
        )

        calendarView.scrollToMonth(currentMonth)

        calendarView.dayBinder = object : MonthDayBinder<DayViewContainer> {
            override fun create(view: View) = DayViewContainer(view)

            override fun bind(container: DayViewContainer, data: CalendarDay) {
                val textView = container.textView
                val dotView = container.dotView
                textView.text = data.date.dayOfMonth.toString()

                if (data.position == DayPosition.MonthDate) {
                    val hasEvent = dataList.contains(data.date)
                    dotView.isVisible = hasEvent

                    if (data.date == LocalDate.now()) {
                        textView.setBackgroundResource(R.drawable.today_bg)
                        textView.setTextColor(Color.WHITE)

                        if (hasEvent) {
                            dotView.backgroundTintList = ColorStateList.valueOf(Color.WHITE)
                        }
                    } else {
                        textView.background = null
                        textView.setTextColor(Color.BLACK)

                        if (hasEvent) {
                            dotView.backgroundTintList = ColorStateList.valueOf(Color.BLACK)
                        }
                    }

                } else {
                    textView.setTextColor(Color.GRAY)
                    textView.background = null
                    dotView.hide()
                }
            }
        }

        calendarView.monthHeaderBinder = object : MonthHeaderFooterBinder<MonthHeaderContainer> {
            override fun create(view: View) = MonthHeaderContainer(view)

            override fun bind(container: MonthHeaderContainer, data: CalendarMonth) {
                container.textView.text =
                    data.yearMonth.month.name.lowercase().replaceFirstChar { it.uppercase() }.plus(data.yearMonth.year)

            }
        }
    }

}