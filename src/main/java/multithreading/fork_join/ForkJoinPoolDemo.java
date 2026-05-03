package multithreading.fork_join;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinPoolDemo {
    public static void main(String[] args) {
        int[] arr = new int[100];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(10) + 1;
        }
        int searchEl = random.nextInt(10) + 1;

        ForkJoinPool pool = new ForkJoinPool(Runtime.getRuntime().availableProcessors());
        SearchOccurrenceTask task = new SearchOccurrenceTask(arr, 0, arr.length - 1, searchEl);
        Integer occurrence = pool.invoke(task);
        System.out.println("Array is: " + Arrays.toString(arr));
        System.out.printf("%d found %d time(s) ", searchEl, occurrence);
    }
}


class SearchOccurrenceTask extends RecursiveTask<Integer> {

    int[] arr;
    int start;
    int end;
    int searchElement;

    public SearchOccurrenceTask(int[] arr, int start, int end, int searchElement) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.searchElement = searchElement;
    }

    @Override
    protected Integer compute() {
        int size = end - start + 1;
        if (size > 50) {
            int mid = (start + end) / 2;
            SearchOccurrenceTask task1 = new SearchOccurrenceTask(arr, start, mid, searchElement);
            SearchOccurrenceTask task2 = new SearchOccurrenceTask(arr, mid + 1, end, searchElement);

            task1.fork();
            task2.fork();

            return task1.join() + task2.join();
        }
        return search();
    }

    private Integer search() {
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (arr[i] == searchElement) {
                count++;
            }
        }
        return count;

    }
}

/*
        Fork Join framework
         - concurrency framework introduced in Java 7 to simplify parallel programming
         - takes advantage of multicore processors by dividing tasks into smaller
           sub-tasks, executing them in parallel and then combining their results together
         - Fork Join is similar to Executor Service

         FJ vs executor service
          - task producing subtask
                - A task is capable of creating subtasks to simplify
                  the problem being solved, this is the standard divide and conquer approach
          - per thread queuing and work stealing
                - in executor service, there is a shared task queue, in the FJ framework, there
                  is a dedicated task queue
                - there is also a mechanism of load balancing where a thread could pick a task from
                  the other queue, this called work stealing

         FJ uses
          - utilization fo multicore processors
          - simplified parallelism
          - efficient work stealing algorithms

        FJ concepts
          - Forking
            - breaking down large tasks into smaller subtasks which can be executed concurrently
            - this can be achieved the fork() provided by the fork join Task class
          - Joining
            - process of waiting for the completion of a forked task and combining its results
              this is done using the join() method

        FJ Pool
          - it is a specialized implementation of the Executor interface and its designed so to
            support the fork join framework, it's optimized for parallel processing and efficient
            management of tasks which can be broken down into smaller subtasks

 */
