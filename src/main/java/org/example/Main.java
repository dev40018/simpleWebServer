import java.util.concurrent.Semaphore;


/*
    first: create instance of a semaphore
    NOTE: new Semaphore(arg); arg: number of threads that are going to access a resource
 */

public class Main{


Semaphore semaphore = new Semaphore(3);
void main() throws InterruptedException {

    semaphore.acquire(4);// in here program stalls

    System.out.println(semaphore.availablePermits());
}
}
