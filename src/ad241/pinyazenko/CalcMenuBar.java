package ad241.pinyazenko;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;

public class CalcMenuBar {

    public static MenuBar create() {
        MenuBar topMenuBar = new MenuBar();

        Menu viewMenu = new Menu("Вид");
        Menu editMenu = new Menu("Правка");
        Menu helpMenu = new Menu("Справка");

        topMenuBar.getMenus().addAll(viewMenu, editMenu, helpMenu);

        return topMenuBar;
    }
}