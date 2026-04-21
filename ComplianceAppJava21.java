import java.util.*;
import java.util.stream.*;
import java.time.*;
import java.io.*;
import java.util.concurrent.*;
import java.util.function.*;

/**
 * CYBERSECURITY COMPLIANCE MANAGEMENT SYSTEM
 * Java 21+ Compatible Version
 * 
 * This is an alternative implementation that works with Java 21+
 * while still demonstrating all core OOP2 features.
 * Use this version if Java 25 is not available.
 */
public class ComplianceAppJava21 {
    public static void main(String[] args) {
        ComplianceManagerJava21 manager = new ComplianceManagerJava21();
        manager.initializeApplication();
        manager.demonstrateAllFeatures();
    }
}

// Sealed Interface for compliance audit types
sealed interface AuditType permits SecurityAudit, DataProtectionAudit, AccessControlAudit {
    String getAuditName();
    LocalDateTime getScheduledDate();
}

// Record for Audit Result
record AuditResult(
    String auditId,
    AuditType auditType,
    LocalDateTime completedAt,
    int complianceScore,
    List<String> findings
) {
    public AuditResult {
        Objects.requireNonNull(auditId, "Audit ID cannot be null");
        Objects.requireNonNull(auditType, "Audit type cannot be null");
        Objects.requireNonNull(completedAt, "Completion date cannot be null");
    }
}

// Record for Compliance Policy
record CompliancePolicy(
    String policyId,
    String policyName,
    String description,
    LocalDate effectiveDate,
    List<String> applicableTo
) {
    public CompliancePolicy {
        Objects.requireNonNull(policyId);
        Objects.requireNonNull(policyName);
        Objects.requireNonNull(effectiveDate);
    }
}

// Record for Employee/User
record User(
    String userId,
    String name,
    String department,
    LocalDate joinDate,
    boolean isActive
) {}

// Sealed implementation - Security Audit
final class SecurityAudit implements AuditType {
    private final String auditId;
    private final LocalDateTime scheduledDate;
    private final String auditScope;

    SecurityAudit(String auditId, LocalDateTime scheduledDate, String auditScope) {
        this.auditId = auditId;
        this.scheduledDate = scheduledDate;
        this.auditScope = auditScope;
    }

    @Override
    public String getAuditName() {
        return "Security Audit: " + auditScope;
    }

    @Override
    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }

    public String getAuditScope() {
        return auditScope;
    }
}

// Sealed implementation - Data Protection Audit
final class DataProtectionAudit implements AuditType {
    private final String auditId;
    private final LocalDateTime scheduledDate;

    DataProtectionAudit(String auditId, LocalDateTime scheduledDate) {
        this.auditId = auditId;
        this.scheduledDate = scheduledDate;
    }

    @Override
    public String getAuditName() {
        return "Data Protection Audit (GDPR/Privacy)";
    }

    @Override
    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }
}

// Sealed implementation - Access Control Audit
final class AccessControlAudit implements AuditType {
    private final String auditId;
    private final LocalDateTime scheduledDate;

    AccessControlAudit(String auditId, LocalDateTime scheduledDate) {
        this.auditId = auditId;
        this.scheduledDate = scheduledDate;
    }

    @Override
    public String getAuditName() {
        return "Access Control & Authorization Audit";
    }

    @Override
    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }
}

// Main manager class using Java 21+ features
class ComplianceManagerJava21 {
    private List<AuditResult> auditResults = new ArrayList<>();
    private List<CompliancePolicy> policies = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<AuditType> scheduledAudits = new ArrayList<>();
    private ExecutorService executorService;

    ComplianceManagerJava21() {
        this.executorService = Executors.newFixedThreadPool(3);
    }

    void initializeApplication() {
        System.out.println("=== Cybersecurity Compliance Management System ===\n");
        initializePolicies();
        initializeUsers();
        initializeAudits();
    }

    void initializePolicies() {
        policies.add(new CompliancePolicy(
            "POL-001",
            "Data Protection Policy",
            "Governs handling of personal and sensitive data",
            LocalDate.of(2024, 1, 1),
            List.of("Engineering", "HR", "Finance")
        ));
        policies.add(new CompliancePolicy(
            "POL-002",
            "Access Control Policy",
            "Defines user access rights and privileges",
            LocalDate.of(2024, 3, 15),
            List.of("Engineering", "Operations", "Security")
        ));
        policies.add(new CompliancePolicy(
            "POL-003",
            "Incident Response Policy",
            "Procedures for handling security incidents",
            LocalDate.of(2024, 2, 1),
            List.of("Security", "IT Operations")
        ));
    }

    void initializeUsers() {
        users.add(new User("USR-001", "Alice Johnson", "Security", LocalDate.of(2020, 1, 15), true));
        users.add(new User("USR-002", "Bob Smith", "Engineering", LocalDate.of(2021, 3, 10), true));
        users.add(new User("USR-003", "Carol White", "Finance", LocalDate.of(2019, 6, 1), true));
        users.add(new User("USR-004", "David Brown", "HR", LocalDate.of(2022, 9, 20), false));
        users.add(new User("USR-005", "Eve Davis", "Engineering", LocalDate.of(2023, 1, 5), true));
    }

    void initializeAudits() {
        scheduledAudits.add(new SecurityAudit("SA-001", LocalDateTime.of(2024, 5, 15, 9, 0), "Network Security"));
        scheduledAudits.add(new DataProtectionAudit("DPA-001", LocalDateTime.of(2024, 6, 1, 10, 0)));
        scheduledAudits.add(new AccessControlAudit("ACA-001", LocalDateTime.of(2024, 5, 20, 14, 0)));
        scheduledAudits.add(new SecurityAudit("SA-002", LocalDateTime.of(2024, 7, 10, 11, 0), "Application Security"));
    }

    void demonstrateAllFeatures() {
        System.out.println("\n--- DEMONSTRATING JAVA FEATURES ---\n");

        demonstrateSorting();
        demonstrateLambdasAndFunctions();
        demonstrateStreamsAndTerminalOperations();
        demonstrateStreamsIntermediateOperations();
        demonstrateCollectors();
        demonstrateSwitchExpressions();
        demonstrateDateTimeAPI();
        demonstratePatternMatching();
        demonstrateConcurrency();
        generateComplianceReport();
    }

    void demonstrateSorting() {
        System.out.println("1. SORTING (Comparator.comparing)");
        System.out.println("   Sorting policies by effective date:");
        List<CompliancePolicy> sortedPolicies = policies.stream()
            .sorted(Comparator.comparing(CompliancePolicy::effectiveDate))
            .toList();
        sortedPolicies.forEach(p -> System.out.println("   - " + p.policyName() + " (" + p.effectiveDate() + ")"));
        System.out.println();
    }

    void demonstrateLambdasAndFunctions() {
        System.out.println("2. LAMBDAS - Consumer, Predicate, Supplier, Function");
        
        // Predicate: filter active users
        Predicate<User> isActive = User::isActive;
        System.out.println("   Active users (Predicate):");
        users.stream().filter(isActive).forEach(u -> System.out.println("   - " + u.name()));
        
        // Consumer: print audit names
        Consumer<AuditType> printAudit = audit -> System.out.println("   - " + audit.getAuditName());
        System.out.println("   Scheduled audits (Consumer):");
        scheduledAudits.forEach(printAudit);
        
        // Function: calculate tenure in years
        Function<User, Integer> calculateTenure = user -> Year.now().getValue() - user.joinDate().getYear();
        System.out.println("   User tenure (Function):");
        users.stream()
            .filter(isActive)
            .forEach(u -> System.out.println("   - " + u.name() + ": " + calculateTenure.apply(u) + " years"));
        
        // Supplier: generate compliance report ID
        Supplier<String> reportIdGenerator = () -> "RPT-" + System.currentTimeMillis();
        System.out.println("   Generated Report ID (Supplier): " + reportIdGenerator.get());
        System.out.println();
    }

    void demonstrateStreamsAndTerminalOperations() {
        System.out.println("3. STREAMS - Terminal Operations");
        
        // count()
        long auditCount = scheduledAudits.stream().count();
        System.out.println("   Total scheduled audits (count): " + auditCount);
        
        // min() and max()
        Optional<AuditType> firstAudit = scheduledAudits.stream()
            .min(Comparator.comparing(AuditType::getScheduledDate));
        firstAudit.ifPresent(a -> System.out.println("   Earliest audit (min): " + a.getAuditName() + " on " + a.getScheduledDate()));
        
        // findFirst() and findAny()
        Optional<User> securityHead = users.stream()
            .filter(u -> "Security".equals(u.department()))
            .findFirst();
        securityHead.ifPresent(u -> System.out.println("   Security department head (findFirst): " + u.name()));
        
        // allMatch(), anyMatch(), noneMatch()
        boolean allActive = users.stream().allMatch(User::isActive);
        System.out.println("   All users active? (allMatch): " + allActive);
        
        boolean anyEngineering = users.stream().anyMatch(u -> "Engineering".equals(u.department()));
        System.out.println("   Any engineering staff? (anyMatch): " + anyEngineering);
        
        boolean noneInactive = users.stream().noneMatch(u -> !u.isActive());
        System.out.println("   None are inactive? (noneMatch): " + noneInactive);
        
        // forEach()
        System.out.println("   All policies (forEach):");
        policies.forEach(p -> System.out.println("   - " + p.policyName()));
        System.out.println();
    }

    void demonstrateStreamsIntermediateOperations() {
        System.out.println("4. STREAMS - Intermediate Operations");
        
        // filter()
        System.out.println("   Engineering staff (filter):");
        users.stream()
            .filter(u -> "Engineering".equals(u.department()) && u.isActive())
            .forEach(u -> System.out.println("   - " + u.name()));
        
        // map()
        System.out.println("   User names mapped (map):");
        users.stream()
            .map(User::name)
            .forEach(name -> System.out.println("   - " + name));
        
        // distinct()
        System.out.println("   Unique departments (distinct):");
        users.stream()
            .map(User::department)
            .distinct()
            .forEach(dept -> System.out.println("   - " + dept));
        
        // limit()
        System.out.println("   First 2 audits (limit):");
        scheduledAudits.stream()
            .limit(2)
            .map(AuditType::getAuditName)
            .forEach(name -> System.out.println("   - " + name));
        
        // sorted()
        System.out.println("   Users by join date (sorted):");
        users.stream()
            .sorted(Comparator.comparing(User::joinDate))
            .forEach(u -> System.out.println("   - " + u.name() + " (" + u.joinDate() + ")"));
        System.out.println();
    }

    void demonstrateCollectors() {
        System.out.println("5. COLLECTORS");
        
        // Collectors.toMap()
        System.out.println("   User map by ID (Collectors.toMap):");
        Map<String, String> userMap = users.stream()
            .collect(Collectors.toMap(User::userId, User::name));
        userMap.forEach((id, name) -> System.out.println("   - " + id + ": " + name));
        
        // Collectors.groupingBy()
        System.out.println("   Users grouped by department (Collectors.groupingBy):");
        Map<String, List<User>> byDepartment = users.stream()
            .collect(Collectors.groupingBy(User::department));
        byDepartment.forEach((dept, deptUsers) -> {
            System.out.println("   - " + dept + ": " + deptUsers.stream().map(User::name).collect(Collectors.joining(", ")));
        });
        
        // Collectors.partitioningBy()
        System.out.println("   Users partitioned by active status (Collectors.partitioningBy):");
        Map<Boolean, List<User>> byStatus = users.stream()
            .collect(Collectors.partitioningBy(User::isActive));
        System.out.println("   - Active: " + byStatus.get(true).stream().map(User::name).collect(Collectors.joining(", ")));
        System.out.println("   - Inactive: " + byStatus.get(false).stream().map(User::name).collect(Collectors.joining(", ")));
        System.out.println();
    }

    void demonstrateSwitchExpressions() {
        System.out.println("6. SWITCH EXPRESSIONS & PATTERN MATCHING");
        
        System.out.println("   Audit compliance levels:");
        for (int score : new int[]{45, 75, 90}) {
            String level = switch (score / 10) {
                case 9, 10 -> "EXCELLENT";
                case 7, 8 -> "GOOD";
                case 5, 6 -> "SATISFACTORY";
                default -> "FAIL";
            };
            System.out.println("   - Score " + score + ": " + level);
        }
        System.out.println();
    }

    void demonstrateDateTimeAPI() {
        System.out.println("7. DATE/TIME API");
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        
        System.out.println("   Current date: " + today);
        System.out.println("   Current time: " + now);
        
        System.out.println("   Audit scheduling (Date calculations):");
        scheduledAudits.forEach(audit -> {
            Duration daysUntil = Duration.between(now, audit.getScheduledDate());
            System.out.println("   - " + audit.getAuditName() + ": " + Math.abs(daysUntil.toDays()) + " days");
        });
        
        System.out.println("   User tenure analysis:");
        YearMonth currentMonth = YearMonth.now();
        users.stream()
            .filter(User::isActive)
            .forEach(u -> {
                Period tenure = Period.between(u.joinDate(), today);
                System.out.println("   - " + u.name() + ": " + tenure.getYears() + "y " + tenure.getMonths() + "m");
            });
        System.out.println();
    }

    void demonstratePatternMatching() {
        System.out.println("8. PATTERN MATCHING WITH SEALED CLASSES");
        System.out.println("   Audit type analysis:");
        
        for (AuditType audit : scheduledAudits) {
            String details = switch (audit) {
                case SecurityAudit sa -> "Security scope: " + sa.getAuditScope();
                case DataProtectionAudit dpa -> "GDPR/Privacy compliance review";
                case AccessControlAudit aca -> "IAM and authorization review";
            };
            System.out.println("   - " + audit.getAuditName() + " (" + details + ")");
        }
        System.out.println();
    }

    void demonstrateConcurrency() {
        System.out.println("9. CONCURRENCY - ExecutorService");
        System.out.println("   Processing audits concurrently:");
        
        List<Callable<AuditResult>> auditTasks = scheduledAudits.stream()
            .map(this::createAuditTask)
            .toList();
        
        try {
            List<Future<AuditResult>> futures = executorService.invokeAll(auditTasks);
            int taskNumber = 1;
            for (Future<AuditResult> future : futures) {
                try {
                    AuditResult result = future.get(2, TimeUnit.SECONDS);
                    auditResults.add(result);
                    System.out.println("   ✓ Completed: " + result.auditId() + " - Score: " + result.complianceScore() + "%");
                } catch (TimeoutException e) {
                    System.out.println("   ✗ Task " + taskNumber + " timed out");
                }
                taskNumber++;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("   Execution interrupted");
        }
        System.out.println();
    }

    private Callable<AuditResult> createAuditTask(AuditType audit) {
        return () -> {
            Thread.sleep(500);
            Random random = new Random();
            int score = 65 + random.nextInt(35);
            List<String> findings = List.of(
                "Review access logs", 
                "Update security patches",
                "Verify compliance controls"
            );
            return new AuditResult(
                getAuditId(audit),
                audit,
                LocalDateTime.now(),
                score,
                findings
            );
        };
    }

    private String getAuditId(AuditType audit) {
        return switch (audit) {
            case SecurityAudit sa -> sa.getAuditName().replace(" ", "-");
            case DataProtectionAudit dpa -> "GDPR-Review";
            case AccessControlAudit aca -> "IAM-Review";
        };
    }

    void generateComplianceReport() {
        System.out.println("=== COMPLIANCE REPORT ===\n");
        System.out.println("Summary Statistics:");
        System.out.println("- Total Users: " + users.size());
        System.out.println("- Active Users: " + users.stream().filter(User::isActive).count());
        System.out.println("- Policies: " + policies.size());
        System.out.println("- Completed Audits: " + auditResults.size());
        
        if (!auditResults.isEmpty()) {
            double avgScore = auditResults.stream()
                .mapToInt(AuditResult::complianceScore)
                .average()
                .orElse(0);
            System.out.println("- Average Compliance Score: " + String.format("%.1f", avgScore) + "%");
        }
        
        executorService.shutdown();
    }
}
