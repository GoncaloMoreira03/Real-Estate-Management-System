package pt.ipp.isep.dei.esoft.project.ui.console.menu;

import pt.ipp.isep.dei.esoft.project.ui.console.AddRequestUI;
import pt.ipp.isep.dei.esoft.project.ui.console.AnswerAppointmentUI;
import pt.ipp.isep.dei.esoft.project.ui.console.OrderUI;
import pt.ipp.isep.dei.esoft.project.ui.console.ScheduleVisitUI;
import pt.ipp.isep.dei.esoft.project.ui.console.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class ClientUI implements Runnable {

    public ClientUI() {

    }

    @Override
    public void run() {
         List<MenuItem> options = new ArrayList<MenuItem>();

         options.add(new MenuItem("Submit a request", new AddRequestUI()));
         options.add(new MenuItem("Schedule a visit", new ScheduleVisitUI()));
         options.add(new MenuItem("Make an order for a property", new OrderUI()));
         options.add(new MenuItem("Accept or reject an appointment request",new AnswerAppointmentUI()));
         int option = 0;
         do {
             option = Utils.showAndSelectIndex(options,"\n\nRegistered User Menu:");

             if ((option >= 0) && (option < options.size())) {
                 options.get(option).run();
             }
         } while (option != -1);

    }
}
