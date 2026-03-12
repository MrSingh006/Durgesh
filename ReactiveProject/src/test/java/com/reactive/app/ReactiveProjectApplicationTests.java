package com.reactive.app;

import org.junit.jupiter.api.Test;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuple3;

@SpringBootTest
class ReactiveProjectApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void workingWithMono()
	{
//		Mono --> it is implementation of "Publisher" that have 0...1 elements
//		".log" tells us to show complete process in console.
		Mono<String> m1 = Mono
				.just("This is mono data using just method")
				.log();

		/*Since we know subscribe method of "Publisher" has "Subscriber" interface as it's argument
		* so we need to provide implementation to all "Subscriber" methods*/
		m1.subscribe(new Subscriber<String>() {
			@Override
			public void onSubscribe(Subscription s) {

			}

			@Override
			public void onNext(String s) {

			}

			@Override
			public void onError(Throwable t) {

			}

			@Override
			public void onComplete() {

			}
		});

		/*In below steps we are consuming the MONO by subscribing*/

		// Instead of passing Subscriber as "subscribe" method's argument we can pass consumer also:-

		m1.subscribe(data-> System.out.println("Data is : "+data));

		// Replacing above "consumer" inside "subscribe" with method-reference

		m1.subscribe(System.out::println);
	}

	@Test
	void errorMono()
	{
//		Mono<String> m1 = Mono
//				.just("This is mono data")
//				.log();

		/*This is error mono : means whenever someone will subscribe(call) this Mono it will
		* terminate automatically throwing an error*/
		Mono<Object> errorMono = Mono.error(new RuntimeException("Error !!")).log();
		errorMono.subscribe();

	}

	@Test
	void combiningMono()
	{
		// we can do method chaining(combining Mono) in Mono using ".then" method
		Mono<String> m1  = Mono.just("This is 1 Mono").log();
		Mono<String> m2 = Mono.just("This is 2 Mono").then(m1).log();

		m1.subscribe(System.out::println);
		m2.subscribe(System.out::println);

		/*NOTE: .then method only prints last result in MONO chain in our case lat is "m1" so
		* contents of m1 are printed only not m2. This is because .this method does not depend
		* upon contents of m2 it just needs m2 to be completed what m2 generates does not matter*/

		// Analogy

/*		Imagine:
		You eat food (Mono 1)
		After eating, you get dessert (Mono 2)
		Dessert doesn’t depend on what you ate*/
	}

	@Test
	void monoZip()
	{
		// It combines both Mono in array of tuple
		Mono<String> m1 = Mono.just("This is Mono 1 Zip").log();
		Mono<String> m2 = Mono.just("This is Mono 2 Zip").log();

		Mono<Tuple2<String, String>> zippedMono = Mono.zip(m1, m2);

		zippedMono.subscribe(System.out::println);

		// to get individual mono from zip we do

		zippedMono.subscribe(data->{
			System.out.println(data.getT1());
			System.out.println(data.getT2());
		});

		// If we want to add third mono we do

		Mono<Integer> m3 = Mono.just(10).log();

		Mono<Tuple3<String, String, Integer>> zip1 = Mono.zip(m1, m2, m3);
		zip1.subscribe(data->{
			System.out.println(data.getT1());
			System.out.println(data.getT2());
			System.out.println(data.getT3());
		});

		// Like this we can zip n number of Mono
	}

	@Test
	void zipWithMono()
	{
		// This combines two Mono.
		/*NOTE: this is not a static method like "zip" it will be applied upon object of Mono.
		* It combines one Mono with other Mono*/

		Mono<String> m1 = Mono.just("This is Mono 1 ZipWith").log();
		Mono<String> m2 = Mono.just("This is Mono 2 ZipWith").log();

		Mono<Tuple2<String, String>> zipWithMono = m1.zipWith(m2);

		zipWithMono.subscribe(System.out::println);
		System.out.println("---------------------------------");
		zipWithMono.subscribe(data->{
			System.out.println(data.getT1());
			System.out.println(data.getT2());
		});
	}
}
