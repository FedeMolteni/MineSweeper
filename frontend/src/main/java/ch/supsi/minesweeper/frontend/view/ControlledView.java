package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.frontend.controller.EventHandler;
import ch.supsi.minesweeper.backend.business.AbstractModel;

public interface ControlledView extends DataView {

    void initialize(EventHandler eventHandler, AbstractModel model);

}
