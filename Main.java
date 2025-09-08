import Controller.AdmAnimalHelpersController;
import View.AdmAnimalHelpersView;
import Model.AdmAnimalHelpers;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AdmAnimalHelpersController controller = new AdmAnimalHelpersController();
        AdmAnimalHelpersView view = new AdmAnimalHelpersView();

        List<AdmAnimalHelpers> helpers = controller.listarAdmAnimalHelpers();
        view.mostrarAdmAnimalHelpers(helpers);
    }
}
