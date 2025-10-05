package patterns.command;

import model.AdminUnitList;

public class CommandExecutor {
    private AdminUnitList unitList;
    
    public CommandExecutor(AdminUnitList unitList) {
        this.unitList = unitList;
    }
    
    public void executeCommand(AdminUnitCommand command) {
        System.out.println("\nExecuting: " + command.getDescription());
        try {
            command.execute(unitList);
            System.out.println(" Command completed successfully!");
        } catch (Exception e) {
            System.out.println(" Command failed: " + e.getMessage());
        }
    }
    
    public void executeBatch(AdminUnitCommand... commands) {
        System.out.println("Running batch of " + commands.length + " commands...");
        for (AdminUnitCommand command : commands) {
            executeCommand(command);
        }
        System.out.println("All commands executed!");
    }
}