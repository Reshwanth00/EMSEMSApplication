package com.tekpyramid.multithreading;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

import com.tekpyramid.model.Developer;
import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;

public class MultithreadingDemoService {

    private static final int INITIAL_SALARY = 50000;
    private static final int UPDATES_PER_THREAD = 1000;
    private static final int NUMBER_OF_THREADS = 2;
    private static final int INCREMENT_AMOUNT = 1;

    private final EmployeeService employeeService;

    public MultithreadingDemoService(
            EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    // =========================================================
    // 1. THREAD AND RUNNABLE
    // =========================================================

    public void runThreadAndRunnableDemo() {

        System.out.println(
                "\n========== TASK 1: THREAD AND RUNNABLE =========="
        );

        Thread reportThread =
                new EmployeeReportThread();

        reportThread.setName(
                "Report-Thread"
        );

        Thread reportRunnable =
                new Thread(
                        new EmployeeReportTask(),
                        "Report-Runnable"
                );

        reportThread.start();
        reportRunnable.start();

        joinQuietly(reportThread);
        joinQuietly(reportRunnable);

        System.out.println(
                "Task 1 completed."
        );
    }

    // =========================================================
    // 2. THREAD LIFECYCLE AND METHODS
    // =========================================================

    public void runLifecycleDemo() {

        System.out.println(
                "\n========== TASK 2: THREAD LIFECYCLE AND METHODS =========="
        );

        LifecycleReportThread reportThread =
                new LifecycleReportThread();

        System.out.println(
                "State before start: "
                        + reportThread.getState()
        );

        reportThread.setName(
                "Lifecycle-Report"
        );

        System.out.println(
                "Thread name: "
                        + reportThread.getName()
        );

        reportThread.start();

        sleepQuietly(50);

        System.out.println(
                "State after start: "
                        + reportThread.getState()
                        + " | Name: "
                        + reportThread.getName()
        );

        System.out.println(
                "isAlive() while worker is running: "
                        + reportThread.isAlive()
        );

        System.out.println(
                "Calling join(); main thread waits for worker..."
        );

        joinQuietly(reportThread);

        System.out.println(
                "isAlive() after join(): "
                        + reportThread.isAlive()
        );

        System.out.println(
                "Final state: "
                        + reportThread.getState()
        );

        System.out.println(
                "\nDirect run() demonstration:"
        );

        new Runnable() {

            @Override
            public void run() {

                System.out.println(
                        "run() called directly on thread: "
                                + Thread.currentThread().getName()
                );
            }

        }.run();

        System.out.println(
                "Task 2 completed."
        );
    }

    // =========================================================
    // 3. RACE CONDITION
    // =========================================================

    public void runRaceConditionDemo() {

        System.out.println(
                "\n========== TASK 3: RACE CONDITION =========="
        );

        Employee employee =
                createDemoEmployee(
                        INITIAL_SALARY,
                        "EMP-RACE"
                );

        Thread first =
                new Thread(
                        () -> incrementWithoutSynchronization(
                                employee
                        ),
                        "Race-Thread-1"
                );

        Thread second =
                new Thread(
                        () -> incrementWithoutSynchronization(
                                employee
                        ),
                        "Race-Thread-2"
                );

        first.start();
        second.start();

        joinQuietly(first);
        joinQuietly(second);

        int expected =
                INITIAL_SALARY
                        + (
                        UPDATES_PER_THREAD
                                * NUMBER_OF_THREADS
                                * INCREMENT_AMOUNT
                );

        System.out.println(
                "Initial salary = "
                        + INITIAL_SALARY
        );

        System.out.println(
                "Expected salary = "
                        + expected
        );

        System.out.println(
                "Actual salary = "
                        + (int) employee.getSalary()
        );

        System.out.println(
                "Note: this version is intentionally "
                        + "unsynchronized; the observed value "
                        + "may show lost updates."
        );
    }

    private void incrementWithoutSynchronization(
            Employee employee) {

        System.out.println(
                Thread.currentThread().getName()
                        + " executing unsynchronized salary updates"
        );

        for (
                int i = 0;
                i < UPDATES_PER_THREAD;
                i++
        ) {

            employee.setSalary(
                    employee.getSalary()
                            + INCREMENT_AMOUNT
            );
        }
    }

    // =========================================================
    // 4. SYNCHRONIZED METHOD
    // =========================================================

    public void runSynchronizedMethodDemo() {

        System.out.println(
                "\n========== TASK 4: FIX RACE CONDITION - SYNCHRONIZED =========="
        );

        Employee employee =
                createDemoEmployee(
                        INITIAL_SALARY,
                        "EMP-SYNC"
                );

        EmployeeSalaryWorker salaryWorker =
                new EmployeeSalaryWorker(
                        employee
                );

        Thread first =
                new Thread(
                        () -> incrementUsingSynchronizedMethod(
                                salaryWorker
                        ),
                        "Sync-Thread-1"
                );

        Thread second =
                new Thread(
                        () -> incrementUsingSynchronizedMethod(
                                salaryWorker
                        ),
                        "Sync-Thread-2"
                );

        first.start();
        second.start();

        joinQuietly(first);
        joinQuietly(second);

        int expected =
                INITIAL_SALARY
                        + (
                        UPDATES_PER_THREAD
                                * NUMBER_OF_THREADS
                                * INCREMENT_AMOUNT
                );

        System.out.println(
                "Initial salary = "
                        + INITIAL_SALARY
        );

        System.out.println(
                "Expected salary = "
                        + expected
        );

        System.out.println(
                "Actual salary = "
                        + (int) employee.getSalary()
        );

        System.out.println(
                "Required result: actual salary must be 52000."
        );
    }

    private void incrementUsingSynchronizedMethod(
            EmployeeSalaryWorker salaryWorker) {

        System.out.println(
                Thread.currentThread().getName()
                        + " executing synchronized method updates"
        );

        for (
                int i = 0;
                i < UPDATES_PER_THREAD;
                i++
        ) {

            salaryWorker.incrementSalary();
        }
    }

    // =========================================================
    // 5. OBJECT LOCK + CLASS LOCK
    // =========================================================

    public void runObjectAndClassLockDemo() {

        System.out.println(
                "\n========== TASK 5: OBJECT LOCK + CLASS LOCK =========="
        );

        runSynchronizedBlockAndObjectLock();

        runClassLevelLock();
    }

    // =========================================================
    // SYNCHRONIZED BLOCK + OBJECT LOCK
    // =========================================================

    private void runSynchronizedBlockAndObjectLock() {

        System.out.println(
                "\n----- synchronized block + object lock -----"
        );

        Employee employee =
                createDemoEmployee(
                        INITIAL_SALARY,
                        "EMP-BLOCK"
                );

        EmployeeSalaryWorker salaryWorker =
                new EmployeeSalaryWorker(
                        employee
                );

        Thread first =
                new Thread(
                        () -> incrementUsingSynchronizedBlock(
                                salaryWorker
                        ),
                        "Block-Thread-1"
                );

        Thread second =
                new Thread(
                        () -> incrementUsingSynchronizedBlock(
                                salaryWorker
                        ),
                        "Block-Thread-2"
                );

        first.start();
        second.start();

        joinQuietly(first);
        joinQuietly(second);

        int expected =
                INITIAL_SALARY
                        + (
                        UPDATES_PER_THREAD
                                * NUMBER_OF_THREADS
                                * INCREMENT_AMOUNT
                );

        System.out.println(
                "Initial salary = "
                        + INITIAL_SALARY
        );

        System.out.println(
                "Expected salary = "
                        + expected
        );

        System.out.println(
                "Actual salary = "
                        + (int) employee.getSalary()
        );

        System.out.println(
                "\nObject lock demonstration:"
        );

        Employee emp1 =
                createDemoEmployee(
                        50000,
                        "EMP-LOCK-1"
                );

        Employee emp2 =
                createDemoEmployee(
                        50000,
                        "EMP-LOCK-2"
                );

        Thread emp1Thread =
                new Thread(
                        () -> employeeLockDemo(emp1),
                        "Employee-Lock-1"
                );

        Thread emp2Thread =
                new Thread(
                        () -> employeeLockDemo(emp2),
                        "Employee-Lock-2"
                );

        emp1Thread.start();
        emp2Thread.start();

        joinQuietly(emp1Thread);
        joinQuietly(emp2Thread);

        System.out.println(
                "emp1 and emp2 have different object locks, "
                        + "so the two synchronized blocks use "
                        + "different monitors."
        );
    }

    private void incrementUsingSynchronizedBlock(
            EmployeeSalaryWorker salaryWorker) {

        System.out.println(
                Thread.currentThread().getName()
                        + " executing synchronized block updates"
        );

        for (
                int i = 0;
                i < UPDATES_PER_THREAD;
                i++
        ) {

            salaryWorker.incrementSalaryWithBlock();
        }
    }

    private void employeeLockDemo(
            Employee employee) {

        synchronized (employee) {

            System.out.println(
                    Thread.currentThread().getName()
                            + " entering Employee lock for "
                            + employee.getEmployeeId()
            );

            sleepQuietly(100);

            System.out.println(
                    Thread.currentThread().getName()
                            + " leaving Employee lock for "
                            + employee.getEmployeeId()
            );
        }
    }

    // =========================================================
    // 6. CLASS-LEVEL LOCK
    // =========================================================

    private void runClassLevelLock() {

        System.out.println(
                "\n----- class-level lock -----"
        );

        List<String> generatedIds =
                java.util.Collections.synchronizedList(
                        new ArrayList<>()
                );

        Thread first =
                new Thread(
                        () -> generateFiveIds(
                                generatedIds
                        ),
                        "Id-Thread-1"
                );

        Thread second =
                new Thread(
                        () -> generateFiveIds(
                                generatedIds
                        ),
                        "Id-Thread-2"
                );

        first.start();
        second.start();

        joinQuietly(first);
        joinQuietly(second);

        System.out.println(
                "Generated IDs:"
        );

        for (String id : generatedIds) {

            System.out.println(id);
        }

        System.out.println(
                "10 IDs generated: "
                        + generatedIds.size()
                        + ". static synchronized uses "
                        + "a class-level lock."
        );
    }

    private void generateFiveIds(
            List<String> generatedIds) {

        System.out.println(
                "Class-lock task running on thread="
                        + Thread.currentThread().getName()
        );

        for (int i = 0; i < 5; i++) {

            String id =
                    EmployeeIdGenerator.generateId();

            generatedIds.add(
                    id
                            + " generated by "
                            + Thread.currentThread().getName()
            );
        }
    }

    // =========================================================
    // 7. DEADLOCK + PREVENTION
    // =========================================================

    public void runDeadlockAndPreventionDemo() {

        System.out.println(
                "\n========== TASK 6: DEADLOCK AND PREVENTION =========="
        );

        runIntentionalDeadlockDemo();

        runDeadlockPreventionDemo();
    }

    // =========================================================
    // INTENTIONAL DEADLOCK
    // =========================================================

    private void runIntentionalDeadlockDemo() {

        System.out.println(
                "\n----- Intentional Deadlock Demo -----"
        );

        Object employeeLock =
                new Object();

        Object reportLock =
                new Object();

        Thread first =
                new Thread(() -> {

                    synchronized (employeeLock) {

                        System.out.println(
                                "Deadlock-Thread-1 acquired employeeLock"
                        );

                        sleepQuietly(150);

                        synchronized (reportLock) {

                            System.out.println(
                                    "Deadlock-Thread-1 acquired reportLock"
                            );
                        }
                    }

                }, "Deadlock-Thread-1");

        Thread second =
                new Thread(() -> {

                    synchronized (reportLock) {

                        System.out.println(
                                "Deadlock-Thread-2 acquired reportLock"
                        );

                        sleepQuietly(150);

                        synchronized (employeeLock) {

                            System.out.println(
                                    "Deadlock-Thread-2 acquired employeeLock"
                            );
                        }
                    }

                }, "Deadlock-Thread-2");

        /*
         * Daemon threads ensure that this intentionally
         * deadlocked demonstration cannot prevent the
         * EMS process from shutting down.
         */

        first.setDaemon(true);
        second.setDaemon(true);

        first.start();
        second.start();

        joinQuietly(
                first,
                500
        );

        joinQuietly(
                second,
                500
        );

        if (
                first.isAlive()
                        && second.isAlive()
        ) {

            System.out.println(
                    "Deadlock observed: each thread is "
                            + "waiting for the lock held by the other."
            );

        } else {

            System.out.println(
                    "Deadlock did not form in this scheduling run; "
                            + "the lock-order problem is still intentionally demonstrated."
            );
        }
    }

    // =========================================================
    // DEADLOCK PREVENTION
    // =========================================================

    private void runDeadlockPreventionDemo() {

        System.out.println(
                "\n----- Deadlock Prevention Demo -----"
        );

        Object employeeLock =
                new Object();

        Object reportLock =
                new Object();

        Thread first =
                new Thread(() -> {

                    synchronized (employeeLock) {

                        System.out.println(
                                "Prevention-Thread-1 acquired employeeLock"
                        );

                        sleepQuietly(100);

                        synchronized (reportLock) {

                            System.out.println(
                                    "Prevention-Thread-1 acquired reportLock"
                            );
                        }
                    }

                }, "Prevention-Thread-1");

        Thread second =
                new Thread(() -> {

                    synchronized (employeeLock) {

                        System.out.println(
                                "Prevention-Thread-2 acquired employeeLock"
                        );

                        sleepQuietly(100);

                        synchronized (reportLock) {

                            System.out.println(
                                    "Prevention-Thread-2 acquired reportLock"
                            );
                        }
                    }

                }, "Prevention-Thread-2");

        first.start();
        second.start();

        joinQuietly(first);
        joinQuietly(second);

        System.out.println(
                "Both prevention threads completed successfully."
        );
    }

    // =========================================================
    // 8. THREADGROUP
    // =========================================================

    public void runThreadGroupDemo() {

        System.out.println(
                "\n========== TASK 7: THREADGROUP =========="
        );

        ThreadGroup group =
                new ThreadGroup(
                        "ReportWorkers"
                );

        Thread first =
                new Thread(
                        group,
                        () -> reportGroupWork(
                                "Report worker 1"
                        ),
                        "Report-Group-1"
                );

        Thread second =
                new Thread(
                        group,
                        () -> reportGroupWork(
                                "Report worker 2"
                        ),
                        "Report-Group-2"
                );

        first.start();
        second.start();

        System.out.println(
                "Group name: "
                        + group.getName()
        );

        System.out.println(
                "Active count: "
                        + group.activeCount()
        );

        joinQuietly(first);
        joinQuietly(second);

        System.out.println(
                "ThreadGroup report workers completed."
        );
    }

    private void reportGroupWork(
            String message) {

        System.out.println(
                message
                        + " | thread="
                        + Thread.currentThread().getName()
        );

        sleepQuietly(200);
    }

    // =========================================================
    // 9. EXECUTOR SERVICE THREAD POOL
    // =========================================================

    public void runExecutorServiceDemo() {

        System.out.println(
                "\n========== TASK 8: EXECUTORSERVICE THREAD POOL =========="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        // -----------------------------------------------------
        // TASK 1
        // -----------------------------------------------------

        executor.submit(() -> {

            System.out.println(
                    "Task 1 - Total employee count | thread="
                            + Thread.currentThread().getName()
            );

            System.out.println(
                    "Total employees = "
                            + employeeService.getEmployeeCount()
            );
        });

        // -----------------------------------------------------
        // TASK 2
        // -----------------------------------------------------

        executor.submit(() -> {

            System.out.println(
                    "Task 2 - Active employee count | thread="
                            + Thread.currentThread().getName()
            );

            System.out.println(
                    "Active employees = "
                            + getStatusCount("Active")
            );
        });

        // -----------------------------------------------------
        // TASK 3
        // -----------------------------------------------------

        executor.submit(() -> {

            System.out.println(
                    "Task 3 - Average salary | thread="
                            + Thread.currentThread().getName()
            );

            System.out.printf(
                    "Average salary = %.2f%n",
                    employeeService.getAverageSalary()
            );
        });

        executor.shutdown();

        try {

            if (
                    !executor.awaitTermination(
                            5,
                            TimeUnit.SECONDS
                    )
            ) {

                System.out.println(
                        "Executor did not finish within "
                                + "the demo timeout."
                );
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Executor demo interrupted."
            );
        }

        System.out.println(
                "ExecutorService shutdown completed."
        );
    }

    // =========================================================
    // 10. CALLABLE + FUTURE
    // =========================================================

    public void runCallableFutureDemo() {

        System.out.println(
                "\n========== TASK 9: CALLABLE AND FUTURE =========="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        Callable<Integer> task =
                () -> {

                    System.out.println(
                            "TotalEmployeesFutureTask | thread="
                                    + Thread.currentThread().getName()
                    );

                    return employeeService
                            .getEmployeeCount();
                };

        Future<Integer> future =
                executor.submit(task);

        System.out.println(
                "Future isDone() before get(): "
                        + future.isDone()
        );

        try {

            Integer count =
                    future.get();

            System.out.println(
                    "Total employees = "
                            + count
            );

            System.out.println(
                    "Future isDone() after get(): "
                            + future.isDone()
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Future task interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "Unexpected task failure: "
                            + e.getCause()
            );
        }

        executor.shutdown();

        // -----------------------------------------------------
        // CALLABLE FAILURE
        // -----------------------------------------------------

        ExecutorService failureExecutor =
                Executors.newFixedThreadPool(1);

        Future<Integer> failedFuture =
                failureExecutor.submit(
                        () -> {

                            throw new RuntimeException(
                                    "Simple Callable failure"
                            );
                        }
                );

        try {

            failedFuture.get();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Callable failure test interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "Expected ExecutionException caught: "
                            + e.getCause().getMessage()
            );
        }

        failureExecutor.shutdown();
    }

    // =========================================================
    // 11. INVOKEALL + INVOKEANY
    // =========================================================

    public void runInvokeAllAndAnyDemo() {

        System.out.println(
                "\n========== TASK 10: INVOKEALL AND INVOKEANY =========="
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        List<Callable<Integer>> reportTasks =
                Arrays.asList(
                        new TotalEmployeesTask(
                                employeeService
                        ),

                        new ActiveEmployeesTask(
                                employeeService
                        ),

                        new InactiveEmployeesTask(
                                employeeService
                        )
                );

        try {

            List<Future<Integer>> futures =
                    executor.invokeAll(
                            reportTasks
                    );

            System.out.println(
                    "invokeAll() results:"
            );

            System.out.println(
                    "TotalEmployeesTask = "
                            + futures.get(0).get()
            );

            System.out.println(
                    "ActiveEmployeesTask = "
                            + futures.get(1).get()
            );

            System.out.println(
                    "InactiveEmployeesTask = "
                            + futures.get(2).get()
            );

            System.out.println(
                    "invokeAll() collects all task results."
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "invokeAll() interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "invokeAll() task failed: "
                            + e.getCause()
            );

        } finally {

            executor.shutdown();
        }

        // =====================================================
        // INVOKE ANY
        // =====================================================

        ExecutorService anyExecutor =
                Executors.newFixedThreadPool(2);

        List<Callable<String>> firstResultTasks =
                Arrays.asList(

                        () -> {

                            System.out.println(
                                    "InvokeAny-Task-300ms | thread="
                                            + Thread.currentThread().getName()
                            );

                            sleepQuietly(300);

                            return "InvokeAny-Task-300ms";
                        },

                        () -> {

                            System.out.println(
                                    "InvokeAny-Task-600ms | thread="
                                            + Thread.currentThread().getName()
                            );

                            sleepQuietly(600);

                            return "InvokeAny-Task-600ms";
                        }
                );

        try {

            String result =
                    anyExecutor.invokeAny(
                            firstResultTasks
                    );

            System.out.println(
                    "invokeAny() returned = "
                            + result
            );

            System.out.println(
                    "invokeAny() returns one completed result."
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "invokeAny() interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "invokeAny() failed: "
                            + e.getCause()
            );

        } finally {

            anyExecutor.shutdown();
        }
    }

    // =========================================================
    // 12. VOLATILE - VISIBILITY
    // =========================================================

    public void runVolatileVisibilityDemo() {

        System.out.println(
                "\n========== TASK 11: VOLATILE - VISIBILITY =========="
        );

        VolatileWorker worker =
                new VolatileWorker();

        Thread workerThread =
                new Thread(
                        worker,
                        "Volatile-Worker"
                );

        workerThread.start();

        sleepQuietly(1000);

        System.out.println(
                "Main thread calls stopWorker() on "
                        + workerThread.getName()
        );

        worker.stopWorker();

        joinQuietly(workerThread);

        System.out.println(
                "Volatile visibility demonstration completed."
        );
    }

    // =========================================================
    // 13. EDGE CASES + VISIBILITY VS ATOMICITY
    // =========================================================

    public void runEdgeCasesDemo() {

        System.out.println(
                "\n========== TASK 12: EDGE CASES =========="
        );

        edgeCaseRunDirectly();

        edgeCaseStartTwice();

        edgeCaseInterruptSleepingWorker();

        edgeCaseInterruptJoin();

        edgeCaseSubmitAfterShutdown();

        edgeCaseCallableFailure();

        edgeCaseFutureWaitsForCompletion();

        edgeCaseDeadlockPrevention();

        edgeCaseVolatileCounter();

        System.out.println(
                "\n----- Visibility vs Atomicity -----"
        );

        visibilityVsAtomicity();
    }

    // =========================================================
    // E1 - RUN DIRECTLY
    // =========================================================

    private void edgeCaseRunDirectly() {

        System.out.println(
                "\nE1 - run() directly"
        );

        new Thread(
                () -> System.out.println(
                        "run() directly executes on: "
                                + Thread.currentThread().getName()
                ),
                "Run-Direct-Thread"
        ).run();
    }

    // =========================================================
    // E2 - START TWICE
    // =========================================================

    private void edgeCaseStartTwice() {

        System.out.println(
                "\nE2 - start() twice"
        );

        Thread thread =
                new Thread(
                        () -> System.out.println(
                                "First start() executed on: "
                                        + Thread.currentThread().getName()
                        ),
                        "Start-Twice-Thread"
                );

        thread.start();

        joinQuietly(thread);

        try {

            thread.start();

        } catch (IllegalThreadStateException e) {

            System.out.println(
                    "Expected IllegalThreadStateException caught."
            );
        }
    }

    // =========================================================
    // E3 - INTERRUPT SLEEPING WORKER
    // =========================================================

    private void edgeCaseInterruptSleepingWorker() {

        System.out.println(
                "\nE3 - interrupt sleeping worker"
        );

        Thread worker =
                new Thread(
                        () -> {

                            try {

                                Thread.sleep(5000);

                            } catch (InterruptedException e) {

                                System.out.println(
                                        "Sleeping worker interrupted; "
                                                + "InterruptedException handled."
                                );
                            }

                        },
                        "Sleeping-Worker"
                );

        worker.start();

        sleepQuietly(100);

        worker.interrupt();

        joinQuietly(worker);
    }

    // =========================================================
    // E4 - INTERRUPT JOIN
    // =========================================================

    private void edgeCaseInterruptJoin() {

        System.out.println(
                "\nE4 - interrupt thread waiting in join()"
        );

        Thread worker =
                new Thread(
                        () -> sleepQuietly(1000),
                        "Join-Worker"
                );

        Thread waiter =
                new Thread(
                        () -> {

                            try {

                                System.out.println(
                                        "Join waiter calling join()..."
                                );

                                worker.join();

                            } catch (InterruptedException e) {

                                System.out.println(
                                        "Join waiter interrupted; "
                                                + "InterruptedException handled."
                                );
                            }

                        },
                        "Join-Waiter"
                );

        worker.start();

        waiter.start();

        sleepQuietly(100);

        waiter.interrupt();

        joinQuietly(waiter);

        joinQuietly(worker);
    }

    // =========================================================
    // E5 - SUBMIT AFTER SHUTDOWN
    // =========================================================

    private void edgeCaseSubmitAfterShutdown() {

        System.out.println(
                "\nE5 - submit after executor.shutdown()"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        executor.shutdown();

        try {

            executor.submit(
                    () -> System.out.println(
                            "This should not run."
                    )
            );

        } catch (RejectedExecutionException e) {

            System.out.println(
                    "Expected RejectedExecutionException caught."
            );
        }
    }

    // =========================================================
    // E6 - CALLABLE EXCEPTION
    // =========================================================

    private void edgeCaseCallableFailure() {

        System.out.println(
                "\nE6 - Callable throws exception"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        Future<Integer> future =
                executor.submit(
                        () -> {

                            throw new RuntimeException(
                                    "Callable failed intentionally"
                            );
                        }
                );

        try {

            future.get();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Callable failure test interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "Expected ExecutionException caught."
            );

        } finally {

            executor.shutdown();
        }
    }

    // =========================================================
    // E7 - FUTURE GET WAITS
    // =========================================================

    private void edgeCaseFutureWaitsForCompletion() {

        System.out.println(
                "\nE7 - Future.get() before completion"
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(1);

        Future<String> future =
                executor.submit(
                        () -> {

                            sleepQuietly(300);

                            return "Future result ready";
                        }
                );

        System.out.println(
                "Future isDone() before get(): "
                        + future.isDone()
        );

        try {

            System.out.println(
                    "Calling get(); it waits for the result..."
            );

            System.out.println(
                    "Result = "
                            + future.get()
            );

            System.out.println(
                    "Future isDone() after get(): "
                            + future.isDone()
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Future wait interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "Future task failed: "
                            + e.getCause()
            );

        } finally {

            executor.shutdown();
        }
    }

    // =========================================================
    // E8 - DEADLOCK PREVENTION
    // =========================================================

    private void edgeCaseDeadlockPrevention() {

        System.out.println(
                "\nE8 - deadlock prevention version"
        );

        runDeadlockPreventionDemo();
    }

    // =========================================================
    // E9 - VOLATILE COUNTER
    // =========================================================

    private void edgeCaseVolatileCounter() {

        System.out.println(
                "\nE9 - volatile counter++"
        );

        class VolatileCounter {

            private volatile int counter = 0;

            void increment() {

                counter =
                        counter + 1;

                Thread.yield();
            }

            int getCounter() {

                return counter;
            }
        }

        VolatileCounter counter =
                new VolatileCounter();

        Thread first =
                new Thread(
                        () -> {

                            for (
                                    int i = 0;
                                    i < UPDATES_PER_THREAD;
                                    i++
                            ) {

                                counter.increment();
                            }

                        },
                        "Volatile-Counter-1"
                );

        Thread second =
                new Thread(
                        () -> {

                            for (
                                    int i = 0;
                                    i < UPDATES_PER_THREAD;
                                    i++
                            ) {

                                counter.increment();
                            }

                        },
                        "Volatile-Counter-2"
                );

        first.start();

        second.start();

        joinQuietly(first);

        joinQuietly(second);

        System.out.println(
                "Expected counter = 2000"
        );

        System.out.println(
                "Actual counter = "
                        + counter.getCounter()
        );

        System.out.println(
                "Conclusion: volatile provides visibility, "
                        + "but volatile counter++ is not atomic."
        );
    }

    // =========================================================
    // VISIBILITY VS ATOMICITY
    // =========================================================

    private void visibilityVsAtomicity() {

        System.out.println(
                "Visibility: the volatile running flag "
                        + "is observed by the worker."
        );

        System.out.println(
                "Atomicity: volatile int counter++ "
                        + "is not an atomic operation; final "
                        + "value is not guaranteed to be 2000."
        );
    }

    // =========================================================
    // HELPER - CREATE DEMO EMPLOYEE
    // =========================================================

    private Employee createDemoEmployee(
            double salary,
            String employeeId) {

        return new Developer(
                employeeId,
                "Thread Demo Employee",
                30,
                "Male",
                employeeId.toLowerCase()
                        + "@example.com",
                "9000000000",
                "Software Development",
                salary,
                "01-01-2024",
                "Active"
        );
    }

    // =========================================================
    // HELPER - STATUS COUNT
    // =========================================================

    private int getStatusCount(
            String status) {

        Map<String, Set<Employee>> index =
                employeeService
                        .getEmployeesByStatus();

        Set<Employee> employees =
                index.get(status);

        return employees == null
                ? 0
                : employees.size();
    }

    // =========================================================
    // HELPER - JOIN
    // =========================================================

    private void joinQuietly(
            Thread thread) {

        try {

            thread.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Join interrupted for "
                            + thread.getName()
            );
        }
    }

    // =========================================================
    // HELPER - TIMED JOIN
    // =========================================================

    private void joinQuietly(
            Thread thread,
            long timeoutMillis) {

        try {

            thread.join(
                    timeoutMillis
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Timed join interrupted for "
                            + thread.getName()
            );
        }
    }

    // =========================================================
    // HELPER - SLEEP
    // =========================================================

    private void sleepQuietly(
            long millis) {

        try {

            Thread.sleep(millis);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}