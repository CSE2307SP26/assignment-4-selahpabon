package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	// Tests that spellchecker can tell us how many words it knows about
	@Test
	public void testHowManyWords() {
		// 1. Create the object to be tested
		SpellChecker spellChecker = new SpellChecker();

		// 2. Call the method being tested
		int words = checker.getNumberOfWords();

		// 3. Use assertions to validate
		assertEquals(0, words);
	}

	// Tests that number of words spellchecker knows goes up by one when a new word
	// is added
	@Test
	public void testNewWordAdded() {
		spellChecker.addWord("hello");

		int words = spellChecker.getNumberOfWords();

		assertEquals(1, words);
	}

	// Tests that if a word is added that is already contained in the spellchecker,
	// then the number of words contained in the spellchecker should not change
	@Test
	public void testWordAlreadyContained() {
		spellChecker.addWord("hello");
		spellChecker.addWord("hello");

		int words = spellChecker.getNumberOfWords();

		assertEquals(1, words);
	}

	// Tests that the spellchecker should be able to accept a properly spelled word
	// and return an indication that it is properly spelled
	@Test
	public void testProperlySpelledWord() {
		spellChecker.addWord("hello");

		boolean isSpelledCorrectly = spellChecker.isSpelledCorrectly("hello");

		assertEquals(true, isSpelledCorrectly);
	}

	// Tests that the spellchecker should be able to accept an improperly spelled
	// word and return an indication that it is improperly spelled
	@Test
	public void testImproperlySpelledWord() {
		spellChecker.addWord("hello");

		boolean isSpelledCorrectly = spellChecker.isSpelledCorrectly("helo");

		assertEquals(false, isSpelledCorrectly);
	}

	// Tests that the spellchecker should ignore case when checking how words are
	// spelled (i.e. "cat" and "CaT" are both properly spelled as long as "cat" (or
	// "Cat" or "caT", etc.) appears in our spellchecker.
	@Test
	public void testIgnoreCase() {
		spellChecker.addWord("cat");

		boolean isSpelledCorrectly = spellChecker.isSpelledCorrectly("CaT");

		assertEquals(true, isSpelledCorrectly);
	}

	// Tests that the spellchecker should be able to recommend a properly spelled
	// word for any String that it is given. In other words, if I were to input the
	// String "bamk", the spell checker could suggest that the word "bank" is
	// properly spelled, meaning that the word "bank" is the alphabetically closest
	// word in the spellchecker to the given String "bamk"
	@Test
	public void testRecommendWord() {
		spellChecker.addWord("bank");

		String recommendedWord = spellChecker.recommendWord("bamk");

		assertEquals("bank", recommendedWord);
	}

	// Tests that if we ask the spellchecker to suggest a properly spelled word for
	// a String that is already properly spelled, it should simply return the
	// original word.
	@Test
	public void testRecommendProperlySpelledWord() {
		spellChecker.addWord("hello");

		String recommendedWord = spellChecker.recommendWord("hello");

		assertEquals("hello", recommendedWord);
	}

	// Tests that if we ask the spellchecker to suggest a synonym, it should return
	// a synonym for the given word.
	@Test
	public void testRecommendSynonym() {
		spellChecker.addWord("happy");
		spellChecker.addWord("joyful");

		String recommendedWord = spellChecker.recommendWord("happy");

		assertEquals("joyful", recommendedWord);
	}

	// Tests that if we ask the spellchecker for the definition of a word, it should
	// return the definition of the word.
	@Test
	public void testGetDefinition() {
		spellChecker.addWord("hello");
		spellChecker.addDefinition("a popular greeting.");

		String definition = spellChecker.getDefinition("hello");

		assertEquals("a popular greeting.", definition);
	}
}
