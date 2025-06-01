package ch.supsi.minesweeper.frontend.view;

import ch.supsi.minesweeper.backend.business.AbstractModel;

public interface UncontrolledView extends DataView {

    void initialize(AbstractModel model);

}
