package ui;

import model.EventLog;

//main, just calls the user terminal 
public class Main {
    
    //EFFECT: creates the GUI and calls in the same isnstacne, thows exception if on occurs.
    public static void main(String[] args) throws Exception {
        //new UserTerminal();
        new BookLogGUI();
        ConsolePrinter printer = new ConsolePrinter();
        printer.printLog(EventLog.getInstance());
    }
}
