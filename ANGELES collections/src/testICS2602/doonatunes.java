
package testICS2602;
import javax.sound.midi.*;

public class doonatunes {
    public static void main(String[] args) {
        try {
            // Create a new Sequencer
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();

            // Create a new Sequence
            Sequence sequence = new Sequence(Sequence.PPQ, 4);

            // Create a new Track
            Track track = sequence.createTrack();

            // Define notes and their durations
            int[] notes = {60, 62, 64, 65, 67, 69, 71, 72}; // MIDI note values (C major scale)
            int[] durations = {20, 20, 20, 20, 20, 20, 20, 20}; // Duration in milliseconds

            // Add notes to the track
            for (int i = 0; i < notes.length; i++) {
                int note = notes[i];
                int duration = durations[i];

                // Create a new Note On event
                MidiEvent noteOn = new MidiEvent(new ShortMessage(ShortMessage.NOTE_ON, 0, note, 100), i * 20);

                // Create a new Note Off event (end of the note)
                MidiEvent noteOff = new MidiEvent(new ShortMessage(ShortMessage.NOTE_OFF, 0, note, 100), (i + 1) * 20);

                // Add both events to the track
                track.add(noteOn);
                track.add(noteOff);
            }

            // Set the sequence in the sequencer
            sequencer.setSequence(sequence);

            // Start playing the tune
            sequencer.start();

            // Wait for the tune to finish playing
            while (sequencer.isRunning()) {
                Thread.sleep(100);
            }

            // Close the sequencer when done
            sequencer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
