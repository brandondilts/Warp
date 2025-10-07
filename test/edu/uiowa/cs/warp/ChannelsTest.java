package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(2)
class ChannelsTest {
	
	private Channels channels;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception{
		channels = new Channels(5, true);
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	
	//a. getChannelSet()
	
	@Test
	void test1_getChannelSet_getsProperHashset() {
		channels.addNewChannelSet();
		HashSet<String> expected = new HashSet<String>();
		//Create a HashSet that addNewChannelSet should of created and getChannelSet will get
		for (int i = 0; i < 5; i++) {
	        expected.add(String.valueOf(i));
	        }
		assertEquals(expected, channels.getChannelSet(0), "Returns the ChannelSet that was add");
	}
	
	@Test
	void test2_getChannelSet_outOfBoundsException() {
		assertThrows(IndexOutOfBoundsException.class, () -> channels.getChannelSet(0), "invalid timeslot, no channels added");
	}

	
	//b. addNewChannelSet()
	
	@Test
	void test1_addNewChannelSet_addOneChannelSet() {
		//Adding new channelset should increase the size of the ArrayList they are stored in
		channels.addNewChannelSet();
        assertEquals(1, channels.channelsAvailable.size(), "One ChannelSet added");
	}

	@Test
	void test2_addNewChannelSet_addMultipleChannelSets() {
		//Adding new channelset should increase the size of the ArrayList they are stored in
		channels.addNewChannelSet();
		channels.addNewChannelSet();
		channels.addNewChannelSet();
		channels.addNewChannelSet();
		channels.addNewChannelSet();
        assertEquals(5, channels.channelsAvailable.size(), "5 ChannelSets added");
	}
	
	@Test
	void test3_addNewChannelSet_addedCorrectChannelSet() {
		//Checking if addNewChannelSet creates the correct HashSet
		channels.addNewChannelSet();
		//Create HashSet addNewChannelSet should've created
		HashSet<String> expected = new HashSet<String>();
		for (int i = 0; i < 5; i++) {
	        expected.add(String.valueOf(i));
	      }
        assertEquals(expected, channels.channelsAvailable.get(0), "One ChannelSet added");
	}
	
	@Test
	void test4_addNewChannelSet_addOneEmptyChannelSet() {
		//Even if ChannelSet is empty, still should add new ChannelSet
		Channels emptychannels = new Channels(0, true);
		emptychannels.addNewChannelSet();
		HashSet<String> expected = new HashSet<String>();
        assertEquals(expected, emptychannels.channelsAvailable.get(0), "One ChannelSet with nChannels = 0 added");
	}
	
	//c. isEmpty()
	
	@Test
	void test1_isEmpty_timeSlotIsEmpty() {
		//Removing all channels should make time slot be empty
		channels.addNewChannelSet();
		//Removes all channels from time slot
		for(int i = 0; i < 5; i++) {
			channels.removeChannel(0, String.valueOf(i));
			}
		assertEquals(true, channels.isEmpty(0), "All Channels Removed");
	}
	
	@Test
	void test2_isEmpty_timeSlotIsNotEmpty() {
		//Adding a channel set then not changing means time slot isn't empty
		channels.addNewChannelSet();
		assertEquals(false, channels.isEmpty(0), "No Channels Removed");
	}
	
	@Test
    void test3_isEmpty_partiallyEmptySet() {
		//Removing some, but not all channels from a time slot means it shouldn't be empty
		channels.addNewChannelSet();
        channels.removeChannel(0, "1");
        channels.removeChannel(0, "2");
        assertEquals(false, channels.isEmpty(0), "Some Channels Removed, but not all");
    }

	@Test
	void test4_isEmpty_removedAllThenAddedChannel() {
		//Removing all channels from time slot, then adding one means it's not empty
		channels.addNewChannelSet();
		//Remove all channels
		for(int i = 0; i < 5; i++) {
			channels.removeChannel(0, String.valueOf(i));
		}
		channels.addChannel(0, "0");
		assertEquals(false, channels.isEmpty(0), "All Channels Removed then one added back");
	}
	
	@Test
    void test5_isEmpty_outOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> channels.isEmpty(0), "Invalid timeslot");
    }
	
	
	//d. removeChannel()
	
	@Test
	void test1_removeChannel_removeOneChannel() {
		channels.addNewChannelSet();
		//Remove last element in Channel Set
		channels.removeChannel(0, "4");
		//Creating HashSet that addNewChannelSet creates without the last element
		HashSet<String> expected = new HashSet<String>();
		for (int i = 0; i < 4; i++) {
	        expected.add(String.valueOf(i));
	        }
        assertEquals(expected, channels.channelsAvailable.get(0), "One Channel removed");
	}
	
	@Test
	void test2_removeChannel_removeAllChannels() {
		//Removing all channels from time slot should make the HashSet there empty
		channels.addNewChannelSet();
		//Removes all channels from a time slot
		for(int i = 0; i < 5; i++) {
			channels.removeChannel(0, String.valueOf(i));
			}
		HashSet<String> expected = new HashSet<String>();
        assertEquals(expected, channels.channelsAvailable.get(0), "One Channel removed");
	}

	@Test
	void test3_removeChannel_removeAddRemove() {
		//Removing the last element, adding it back, then removing it again, should only remove last element
		channels.addNewChannelSet();
		channels.removeChannel(0, "4");
		channels.addChannel(0, "4");
		channels.removeChannel(0, "4");
		//Creating HashSet that addNewChannelSet creates without the last element
		HashSet<String> expected = new HashSet<String>();
		for (int i = 0; i < 4; i++) {
	        expected.add(String.valueOf(i));
	        }
        assertEquals(expected, channels.channelsAvailable.get(0), "One Channel removed, added back, then removed again");
	}
	
	@Test
	void test4_removeChannel_removeNonexistentChannel() {
		//Trying to remove non existent channel should do nothing and return false
		channels.addNewChannelSet();
		assertEquals(false, channels.removeChannel(0, "5"), "Try to remove nonexistent channel");
	}
	
	@Test
    void test5_removeChannel_outOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> channels.removeChannel(0, "0"), "Invalid timeslot");
    }
	
	
	//e. addChannel()
	
	@Test
	void test1_addChannel_addOneChannel() {
		channels.addNewChannelSet();
		channels.addChannel(0, "5");
		HashSet<String> expected = new HashSet<String>();
		//Creating HashSet that addNewChannelSet creates with one element added
		for (int i = 0; i < 6; i++) {
	        expected.add(String.valueOf(i));
	        }
        assertEquals(expected, channels.channelsAvailable.get(0), "One Channel added");
	}
	
	@Test
	void test2_addChannel_addMultipleChannels() {
		channels.addNewChannelSet();
		//Add 5 channels
		for(int i = 5; i < 10; i++) {
			channels.addChannel(0, String.valueOf(i));
		    }
		HashSet<String> expected = new HashSet<String>();
		//Creating HashSet that addNewChannelSet creates with five elements added
		for (int i = 0; i < 10; i++) {
	        expected.add(String.valueOf(i));
	        }
        assertEquals(expected, channels.channelsAvailable.get(0), "Added 5 Channels");
	}

	@Test
	void test3_addChannel_addRemoveAdd() {
		//Adding a channel, removing it, then adding it back should only add one additional channel
		channels.addNewChannelSet();
		channels.addChannel(0, "4");
		channels.removeChannel(0, "4");
		channels.addChannel(0, "4");
		//Creating HashSet that addNewChannelSet creates with one element added
		HashSet<String> expected = new HashSet<String>();
		for (int i = 0; i < 5; i++) {
	        expected.add(String.valueOf(i));
	        }
        assertEquals(expected, channels.channelsAvailable.get(0), "One Channel add, then removed, then added back");
	}
	
	@Test
	void test4_addChannel_addExistingChannel() {
		//Adding a channel that already exists should do nothing and return false
		channels.addNewChannelSet();
		assertEquals(false, channels.addChannel(0, "4"), "Try to add existing channel");
	}
	
	@Test
    void test5_addChannel_outOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> channels.addChannel(0, "5"), "Invalid timeslot");
    }

	
	//f. getNumChannels()
	
	@Test
	void test1_GetNumChannels() {
		//Should always return nChannels which never gets changed, in this case 5
		assertEquals(5, channels.getNumChannels(), "Gets nChannels");
	}

}
