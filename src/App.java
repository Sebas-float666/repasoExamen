public class App {
    public static void main(String[] args) throws Exception {
        List<Vehicle> vehicles =
                VehicleData.createVehicles();

        VechicleController controller =
                new VechicleController();

        Set<Vehicle> ordered =
                controller.filterAndOrderVehicles(
                        vehicles,
                        1100
                );

        System.out.println(
                "------ VEHÍCULOS FILTRADOS Y ORDENADOS ------"
        );

        for (Vehicle vehicle : ordered) {

            System.out.println(
                    vehicle.getVehicleCode()
                    + " | "
                    + vehicle.getDriverName()
                    + " | Eficiencia: "
                    + vehicle.getMetrics().calculateEfficiency()
                    + " | Carga: "
                    + vehicle.getMetrics().getLoadWeight()
            );
        }

        System.out.println();
        List<Vehicle> critical =
                controller.classifyAndExtractVehicles(
                        vehicles,
                        "CRITICAL"
                );

        System.out.println(
                "------ VEHÍCULOS CRÍTICOS ------"
        );

        for (Vehicle vehicle : critical) {

            System.out.println(
                    vehicle.getVehicleCode()
                    + " | Prioridad: "
                    + vehicle.getPriority()
            );
        }
    }
}
