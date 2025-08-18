import java.util.concurrent.Semaphore;


/*
    first: create instance of a semaphore
    NOTE: new Semaphore(arg); arg: number of threads that are going to access a resource
 */

Semaphore semaphore = new Semaphore(3);
void main() throws InterruptedException {

    semaphore.acquire();

    //reclaim a permit:
    semaphore.release();
    System.out.println(semaphore.availablePermits()); // number of available permits decreases
}
