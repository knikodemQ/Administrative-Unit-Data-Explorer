package patterns.command;

import model.AdminUnitList;

/**
 * Command pattern interface for AdminUnit operations.
 * Allows encapsulating operations as objects for flexible execution.
 */
public interface AdminUnitCommand {
    /**
     * Execute the command on the given AdminUnitList
     */
    void execute(AdminUnitList adminUnitList);
    
    /**
     * Get description of what this command does
     */
    String getDescription();
}