package com.solvd.fitnesscenter;

import com.solvd.fitnesscenter.collections.AssessmentMap;
import com.solvd.fitnesscenter.collections.PlanQueue;
import com.solvd.fitnesscenter.collections.Repository;
import com.solvd.fitnesscenter.enums.ActivityLevel;
import com.solvd.fitnesscenter.enums.FitnessGoal;
import com.solvd.fitnesscenter.enums.MembershipType;
import com.solvd.fitnesscenter.exceptions.InvalidAgeException;
import com.solvd.fitnesscenter.exceptions.InvalidAssessmentDataException;
import com.solvd.fitnesscenter.exceptions.InvalidPlanDurationException;
import com.solvd.fitnesscenter.interfaces.ClientAction;
import com.solvd.fitnesscenter.interfaces.ClientCondition;
import com.solvd.fitnesscenter.interfaces.DietManageable;
import com.solvd.fitnesscenter.interfaces.Payable;
import com.solvd.fitnesscenter.interfaces.PlanFormatter;
import com.solvd.fitnesscenter.interfaces.Trainable;
import com.solvd.fitnesscenter.model.Client;
import com.solvd.fitnesscenter.model.Employee;
import com.solvd.fitnesscenter.model.FitnessAssessment;
import com.solvd.fitnesscenter.model.Membership;
import com.solvd.fitnesscenter.model.NutritionPlan;
import com.solvd.fitnesscenter.model.Nutritionist;
import com.solvd.fitnesscenter.model.Plan;
import com.solvd.fitnesscenter.model.Receptionist;
import com.solvd.fitnesscenter.model.Specialist;
import com.solvd.fitnesscenter.model.Trainer;
import com.solvd.fitnesscenter.model.WorkoutPlan;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        try {
            Client client = new Client(
                    "Fernando Hashiba",
                    32,
                    "123-456789",
                    79.5,
                    1.89,
                    ActivityLevel.MODERATE,
                    FitnessGoal.GAIN_MUSCLE
            );

            Receptionist receptionist = new Receptionist(
                    "Svetlana Antonova",
                    27,
                    "555-1111",
                    "EMP001",
                    1200.0,
                    "Front Desk",
                    "Morning",
                    1
            );

            Trainer trainer = new Trainer(
                    "Arnold Schwarzenegger",
                    55,
                    "555-2222",
                    "EMP002",
                    1800.0,
                    "Training",
                    "Strength Training",
                    8
            );

            Nutritionist nutritionist = new Nutritionist(
                    "Laura Palmer",
                    27,
                    "555-3333",
                    "EMP003",
                    1700.0,
                    "Nutrition",
                    "LIC12345",
                    50.0
            );

            System.out.println("----- CLIENT REGISTRATION -----");
            receptionist.registerClient(client);
            System.out.println("Total registered clients so far: " + Client.getTotalClients());
            System.out.println();

            System.out.println("----- RECOMMENDATIONS -----");
            String trainingLevel = trainer.recommendTrainingLevel(client);
            int dailyCalories = nutritionist.recommendDailyCalories(client);
            System.out.println("Recommended Training Level: " + trainingLevel);
            System.out.println("Recommended Daily Calories: " + dailyCalories);
            System.out.println();

            double bmi = client.calculateBMI();

            FitnessAssessment assessment = new FitnessAssessment(
                    client.getName(),
                    bmi,
                    3,
                    "Client is healthy and ready for a muscle gain program."
            );

            System.out.println("----- FITNESS ASSESSMENT -----");
            assessment.performAssessment();
            System.out.println();

            WorkoutPlan workoutPlan = new WorkoutPlan(
                    "Muscle Gain",
                    4,
                    12,
                    120.0
            );

            NutritionPlan nutritionPlan = new NutritionPlan(
                    dailyCalories,
                    5,
                    "High Protein",
                    90.0
            );

            Membership membership = new Membership(
                    MembershipType.PREMIUM,
                    3,
                    50.0,
                    true
            );

            System.out.println("----- OBJECTS PRINTED WITH toString() -----");
            Stream.of(client, receptionist, trainer, nutritionist, workoutPlan, nutritionPlan, assessment, membership)
                    .forEach(System.out::println);
            System.out.println();

            System.out.println("----- POLYMORPHISM EXAMPLE: EMPLOYEES -----");
            Employee[] employees = {receptionist, trainer, nutritionist};

            Arrays.stream(employees).forEach(employee -> {
                System.out.println("Role: " + employee.getRole());
                employee.performDuties();
                System.out.println();
            });

            System.out.println("----- POLYMORPHISM EXAMPLE: PLANS -----");
            Plan[] plans = {workoutPlan, nutritionPlan};

            Arrays.stream(plans).forEach(plan -> {
                try {
                    System.out.println(plan);
                    System.out.println("Total cost for 3 months: $" + plan.calculateTotalCost(3));
                    System.out.println();
                } catch (InvalidPlanDurationException e) {
                    System.out.println("Error calculating plan cost: " + e.getMessage());
                }
            });

            System.out.println("----- POLYMORPHISM EXAMPLE: SPECIALISTS -----");
            Specialist[] specialists = {trainer, nutritionist};

            Arrays.stream(specialists)
                    .forEach(specialist ->
                            System.out.println(specialist.getRole() + ": " + specialist.makeRecommendation(client)));
            System.out.println();

            System.out.println("----- INTERFACE POLYMORPHISM EXAMPLE -----");

            Trainable trainableTrainer = trainer;
            System.out.println("Trainable recommendation: " +
                    trainableTrainer.recommendTrainingLevel(client));

            DietManageable dietManageableNutritionist = nutritionist;
            System.out.println("DietManageable recommendation: " +
                    dietManageableNutritionist.recommendDailyCalories(client));

            Payable[] payableServices = {workoutPlan, nutritionPlan, membership};

            Arrays.stream(payableServices).forEach(service -> {
                try {
                    System.out.println("Service total cost for 3 months: $" +
                            service.calculateTotalCost(3));
                } catch (InvalidPlanDurationException e) {
                    System.out.println("Error calculating service cost: " + e.getMessage());
                }
            });
            System.out.println();

            System.out.println("----- equals() AND hashCode() EXAMPLES -----");

            Client anotherClient = new Client(
                    "John McClane",
                    48,
                    "555-1234",
                    80.0,
                    1.92,
                    ActivityLevel.HIGH,
                    FitnessGoal.LOSE_WEIGHT
            );

            System.out.println("client.equals(anotherClient): " + client.equals(anotherClient));
            System.out.println("client.hashCode(): " + client.hashCode());
            System.out.println("anotherClient.hashCode(): " + anotherClient.hashCode());
            System.out.println();

            WorkoutPlan anotherWorkoutPlan = new WorkoutPlan(
                    "Muscle Gain",
                    4,
                    12,
                    120.0
            );

            System.out.println("workoutPlan.equals(anotherWorkoutPlan): " + workoutPlan.equals(anotherWorkoutPlan));
            System.out.println("workoutPlan.hashCode(): " + workoutPlan.hashCode());
            System.out.println("anotherWorkoutPlan.hashCode(): " + anotherWorkoutPlan.hashCode());
            System.out.println();

            Membership anotherMembership = new Membership(
                    MembershipType.PREMIUM,
                    3,
                    50.0,
                    true
            );

            System.out.println("membership.equals(anotherMembership): " + membership.equals(anotherMembership));
            System.out.println("membership.hashCode(): " + membership.hashCode());
            System.out.println("anotherMembership.hashCode(): " + anotherMembership.hashCode());
            System.out.println();

            System.out.println("----- COST SUMMARY -----");
            double workoutCost = workoutPlan.calculateTotalCost(3);
            double nutritionCost = nutritionPlan.calculateTotalCost(3);
            double membershipCost = membership.calculateTotalMembershipCost();
            double totalEstimatedCost = workoutCost + nutritionCost + membershipCost;

            System.out.println("Workout Plan Total Cost: $" + workoutCost);
            System.out.println("Nutrition Plan Total Cost: $" + nutritionCost);
            System.out.println("Membership Total Cost: $" + membershipCost);
            System.out.println("Total Estimated Cost: $" + totalEstimatedCost);
            System.out.println();

            System.out.println("----- COLLECTIONS EXAMPLE -----");

            // 1. ArrayList
            List<Client> clientList = new ArrayList<>();
            clientList.add(client);
            clientList.add(anotherClient);

            // 2. LinkedList
            List<Employee> employeeList = new LinkedList<>();
            employeeList.add(receptionist);
            employeeList.add(trainer);
            employeeList.add(nutritionist);

            // 3. HashSet
            Set<String> departmentSet = new HashSet<>();
            departmentSet.add(receptionist.getDepartment());
            departmentSet.add(trainer.getDepartment());
            departmentSet.add(nutritionist.getDepartment());
            departmentSet.add(trainer.getDepartment()); // duplicate, will not be added

            // 4. ArrayDeque as Queue
            Queue<WorkoutPlan> workoutQueue = new ArrayDeque<>();
            workoutQueue.offer(workoutPlan);
            workoutQueue.offer(anotherWorkoutPlan);

            // 5. HashMap
            Map<String, FitnessAssessment> assessmentMap = new HashMap<>();
            assessmentMap.put(client.getName(), assessment);
            assessmentMap.put(anotherClient.getName(),
                    new FitnessAssessment(
                            anotherClient.getName(),
                            anotherClient.calculateBMI(),
                            2,
                            "Client should begin with a weight loss program."
                    ));

            System.out.println("Clients stored in ArrayList:");
            clientList.stream().forEach(System.out::println);
            System.out.println();

            System.out.println("Employees stored in LinkedList:");
            employeeList.stream()
                    .forEach(employee -> System.out.println(employee.getRole() + " - " + employee.getName()));
            System.out.println();

            System.out.println("Unique departments stored in HashSet:");
            departmentSet.stream().forEach(System.out::println);
            System.out.println();

            System.out.println("Workout plans stored in ArrayDeque Queue:");
            workoutQueue.stream().forEach(System.out::println);
            System.out.println();

            System.out.println("Assessments stored in HashMap:");
            assessmentMap.entrySet()
                    .stream()
                    .forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
            System.out.println();

            System.out.println("----- GENERIC CLASSES EXAMPLE -----");

            Repository<Client> clientRepository = new Repository<>();
            clientRepository.add(client);
            clientRepository.add(anotherClient);

            System.out.println("Clients from generic Repository<T>:");
            clientRepository.getAll().stream().forEach(System.out::println);
            System.out.println();

            PlanQueue<WorkoutPlan> genericWorkoutQueue = new PlanQueue<>();
            genericWorkoutQueue.addPlan(workoutPlan);
            genericWorkoutQueue.addPlan(anotherWorkoutPlan);

            System.out.println("Next plan in generic PlanQueue<T extends Plan>:");
            System.out.println(genericWorkoutQueue.peekNextPlan());
            System.out.println("Processed plan: " + genericWorkoutQueue.processNextPlan());
            System.out.println();

            AssessmentMap<String, FitnessAssessment> assessmentRecords = new AssessmentMap<>();
            assessmentRecords.put(client.getName(), assessment);
            assessmentRecords.put(anotherClient.getName(),
                    new FitnessAssessment(
                            anotherClient.getName(),
                            anotherClient.calculateBMI(),
                            2,
                            "Assessment stored inside generic map."
                    ));

            System.out.println("Entries from generic AssessmentMap<K, V>:");
            assessmentRecords.printEntries();
            System.out.println();

            System.out.println("----- CUSTOM FUNCTIONAL INTERFACES WITH LAMBDAS -----");

            ClientAction welcomeClient = currentClient ->
                    System.out.println("Welcome to the fitness center, " + currentClient.getName() + "!");

            ClientCondition muscleGainCheck = currentClient ->
                    currentClient.getFitnessGoal() == FitnessGoal.GAIN_MUSCLE;

            PlanFormatter planFormatter = currentPlan ->
                    currentPlan.getClass().getSimpleName() + " costs $" + currentPlan.getMonthlyCost() + " per month.";

            welcomeClient.execute(client);
            System.out.println("Is " + client.getName() + " a muscle gain client? " + muscleGainCheck.test(client));
            System.out.println(planFormatter.format(workoutPlan));
            System.out.println(planFormatter.format(nutritionPlan));
            System.out.println();

            System.out.println("----- STREAM + LAMBDA EXAMPLES -----");

            System.out.println("Clients whose goal is muscle gain:");
            clientList.stream()
                    .filter(muscleGainCheck::test)
                    .map(Client::getName)
                    .forEach(System.out::println);
            System.out.println();

            System.out.println("Formatted plan summaries:");
            Arrays.stream(plans)
                    .map(planFormatter::format)
                    .forEach(System.out::println);
            System.out.println();

            long payableServicesCount = Arrays.stream(payableServices).count();
            System.out.println("Total payable services counted with stream: " + payableServicesCount);
            System.out.println();

            boolean hasTrainingDepartment = employeeList.stream()
                    .map(Employee::getDepartment)
                    .anyMatch(department -> department.equals("Training"));

            System.out.println("Is there any employee in Training department? " + hasTrainingDepartment);
            System.out.println();

            System.out.println("----- CUSTOM EXCEPTION TESTS -----");

            try {
                WorkoutPlan badWorkoutPlan = new WorkoutPlan("Test", 3, 8, 100.0);
                System.out.println(badWorkoutPlan.calculateTotalCost(0));
            } catch (InvalidPlanDurationException e) {
                System.out.println("Caught InvalidPlanDurationException: " + e.getMessage());
            }

            try {
                FitnessAssessment badAssessment = new FitnessAssessment(
                        "Test Client",
                        -5.0,
                        3,
                        "Invalid BMI test"
                );
            } catch (InvalidAssessmentDataException e) {
                System.out.println("Caught InvalidAssessmentDataException: " + e.getMessage());
            }

            try {
                Client badClient = new Client(
                        "Wrong Age Client",
                        -2,
                        "000-0000",
                        70.0,
                        1.75,
                        "low",
                        "stay healthy"
                );
            } catch (InvalidAgeException e) {
                System.out.println("Caught InvalidAgeException: " + e.getMessage());
            }

            System.out.println();
            System.out.println("----- FINAL SUMMARY -----");
            System.out.println("Client Name: " + client.getName());
            System.out.println("BMI: " + bmi);
            System.out.println("BMI Category: " + assessment.getBMICategory());
            System.out.println("Membership Type: " + membership.getMembershipType());
            System.out.println("Fitness Center Name: " + Client.FITNESS_CENTER_NAME);
            System.out.println("Membership Registration Fee: $" + Membership.REGISTRATION_FEE);

        } catch (InvalidAgeException e) {
            System.out.println("Main error - invalid age: " + e.getMessage());
        } catch (InvalidPlanDurationException e) {
            System.out.println("Main error - invalid plan duration: " + e.getMessage());
        } catch (InvalidAssessmentDataException e) {
            System.out.println("Main error - invalid assessment data: " + e.getMessage());
        }
    }
}
