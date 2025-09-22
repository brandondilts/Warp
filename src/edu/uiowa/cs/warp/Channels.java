package edu.uiowa.cs.warp;


import java.util.ArrayList;
import java.util.HashSet;

/**
 * Creates a set of Channels that can be kept track of,
 * and the ability to add or remove channels
 * 
 * @author sgoddard
 * @version 1.4
 *
 */
public class Channels {

/**
 * Creates a HashSet to store a number of channels
 */
  private class ChannelSet extends HashSet<String> {
	/**
	 * Serial Version UID
	 */
    private static final long serialVersionUID = 6725256944325470867L;

    /**
     *  default constructor
     */
    private ChannelSet() {
      super();
    }

    /**
     * Constructor for when the number of channels is known
     * @param nChannels number of channels
     */
    private ChannelSet(Integer nChannels) {
      super();
      for (int i = 0; i < nChannels; i++) { // ASSUMES channels range from 0 to nChannels-1
        this.add(String.valueOf(i));
      }
    }
  }

  /**
   * size of the full set of channels
   */
  Integer nChannels; 
  /**
   * determines if the Channels are verbose or not
   */
  Boolean verbose;
  /**
   * ArrayList to hold channels available in each time slot
   */
  ArrayList<ChannelSet> channelsAvailable; 
  /**
   * Creates a set of available channels of a determined number
   * 
   * @param nChannels size of the full set of channels
   * @param verbose determines if the Channels are verbose or not
   */
  Channels(Integer nChannels, Boolean verbose) {
    this.nChannels = nChannels;
    this.verbose = verbose;
    this.channelsAvailable = new ArrayList<ChannelSet>();
  }
  
  /**
   * Gets a channelSet for a specified time slot
   * 
   * @param timeSlot index of time slot
   * @return channel set for the specified time slot
   */
  public HashSet<String> getChannelSet(Integer timeSlot) {
    /* get the channel set for this timeSlot */
    HashSet<String> channelSet = new HashSet<String>(channelsAvailable.get(timeSlot));
    return channelSet;
  }

  /**
   * Adds a new Channel Set to the available channels
   */
  public void addNewChannelSet() {
    var channels = new ChannelSet(nChannels);
    channelsAvailable.add(channels);
  }

  /**
   * Checks to see if a channel set at a specified time slot is empty
   * 
   * @param timeSlot index of time slot
   * @return true if channel set at time slot is empty and false if not
   */
  public Boolean isEmpty(int timeSlot) {
    ChannelSet channelSet = channelsAvailable.get(timeSlot); // get the channel set for this
                                                             // timeSlot
    return channelSet.isEmpty(); // returns true channel set is empty and false if not
  }

  /**
   * Removes a channel from a specified time slot
   * 
   * @param timeSlot index of time slot
   * @param channel channel wanted to be remove
   * @return true if the channel was removed, false if channel doesn't exist
   */
  public Boolean removeChannel(int timeSlot, String channel) {
    Boolean result;
    ChannelSet channels = channelsAvailable.get(timeSlot);
    result = channels.remove(channel);
    return result;
  }

  /**
   * Adds channel to a specified time slot
   * 
   * @param timeSlot index of time slot
   * @param channel channel wanted to be added
   * @return true if channel was added, false if it already existed
   */
  public Boolean addChannel(int timeSlot, String channel) {
    Boolean result;
    ChannelSet channels = channelsAvailable.get(timeSlot); // get a pointer to the channel set
    result = channels.add(channel); // remove the channel, returning the result
    return result;
  }
  
  /**
   * Gets size of the full set of channels
   * @return Size of the full set of channels
   */
  public Integer getNumChannels() {
    return nChannels;
  }

}
