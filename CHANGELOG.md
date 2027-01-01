# Bliss Player changelog

## v0.16.4

- **Music comes back after longer voice typing** (reported 26 December, and before). When something else took the sound for more than a few seconds, Bliss had already given up its place as the playing app, and Android then refused to hand the sound back. It now keeps that place while it waits, asks again once the microphone is quiet, and tries again if it is refused
- **Every question and name box follows your look.** Many of them had stock purple buttons, and stayed light in the dark looks

## v0.16.3

- **Fixed: music went on playing after the car disconnected** when earbuds were still connected. Android moved the sound to them without a word; Bliss now notices that the output it was playing through is gone and pauses

## v0.16.2

- Double-tap a word in any text box to select it, like everywhere else on the phone. Before, a double tap only moved the cursor

## v0.16.1

- **No more music starting when a speaker disconnects.** While a Bluetooth speaker goes away, Android can briefly report it as connected again, and that blip used to trigger the speaker's "play when connected". A speaker now only counts as connected when it really arrives and is still there a couple of seconds later; disconnecting always pauses and stays paused
- **Play always plays.** If a song hit an error, the Play button could do nothing at all until the app was swiped away. Play now restarts the player, retries once more if it is still silent, and otherwise says why and moves to the next song. If another app holds the sound, Bliss says so instead of staying quiet
- **Deleting is instant and honest.** After you tap Allow, the song disappears at once from the library, the queue and the player, and the false "couldn't delete" message is gone (Android had already deleted it)
- **Delete from the queue.** The queue's ⋮ menu and the Details box (in the library and the queue) now have Delete, so you can bin a song while you're hearing it
- Aqua and Super looks: the beige box with a hard border behind Play, Mix and Sort is gone; the buttons sit on the glass

## v0.16.0

- **Sleep timer.** More › Playback controls › Sleep timer (or hold the play button at the bottom) stops the music after 15 minutes to 2 hours, fading it out over the last 20 seconds, or at the end of the song that is playing. The button shows how long is left, and Turn the timer off cancels it

## v0.15.2

- Fixed the thin bright horizontal lines across the moving background: the strips of light were drawn overlapping by a pixel, so every strip edge showed. They now meet exactly and fade smoothly

## v0.15.1

- Rows that scroll sideways (chips, filters, tabs) now fade at the edge where there is more, show a small arrow you can tap, and nudge once when first shown, so it is clear there is more to scroll to

## v0.15.0

- Bliss Player now has the same living background as the rest of Wonderdesk: water and bubbles in Aqua, rolling hills in Bliss and space in Super, following the time of day, answering your taps and holding still in Battery Saver. The Dark look keeps its plain background
- Its own picture in that background: a record that turns slowly, spins up to 33 rpm and lowers its tone arm while music plays, and spins when you flick it
- Called "Bliss Player" everywhere, like in the rest of the suite (home screen, notification, title bar). The title bar shows the app's name on the songs list and the section's name elsewhere, instead of "BlissPlayer: Songs"
- "1 song", "1 artist" and so on instead of "1 songs"

## v0.14.91

- Music comes back after voice typing again: the short beep voice typing plays when it starts or stops was taken for another app playing, and then the music never resumed. Only another app playing for more than a few seconds keeps it paused now

## v0.14.90

- Internal update to the shared animated background used by the other Wonderdesk apps (it holds still in Battery Saver); nothing changes in Bliss Player itself

## v0.14.89

- Internal update to the shared animated background used by the other Wonderdesk apps; nothing changes in Bliss Player itself

## v0.14.88

- Internal update to the shared animated background used by the other Wonderdesk apps; nothing changes in Bliss Player itself

## v0.14.87

- The animated background is drawn directly on the screen at full sharpness (smooth, not pixelated), with smaller, fainter symbols and a subtler grain; long tab names shrink to fit instead of being cut off; selected segments and chips are readable in every look; the warning banner has a solid backing

## v0.14.85

- The list of other Wonderdesk apps no longer shows Cinema: it is part of Memories now

## v0.14.84

- New Settings and about screen in the style of the other Wonderdesk apps, with help buttons: version and what's new, check for updates, send feedback, appearance, background playback and battery, last problems, and the other Wonderdesk apps. Every existing Bliss Player setting is untouched

## v0.14.73

- The About section now links to the rest of the Wonderdesk suite: check for updates in App Hub, send feedback with Pulse, and set the look in Control Room

## v0.14.70

- Music now carries on after you use voice typing: Bliss keeps watching after a pause caused by dictation and resumes once the microphone is free (or after a few quiet seconds if your keyboard hides the microphone), and leaves it alone if another app is really playing audio

## v0.14.66

- The playback controls (previous, play or pause, next, favourite) also appear on the Wonderdesk Launcher's floating button, when it is in use. The notification is unchanged. Turn it off in Control Room


## v0.14.63

- Crashes are now reported the same way as every other Wonderdesk app, through Control Room, instead of only being kept in this app

## v0.14.60

- Music now carries on by itself after voice typing, however long you dictate. Before, a long dictation left it paused until you reopened the app

## v0.14.59

- Text size chosen in Control Room now applies here too, so the player matches the rest of the Wonderdesk suite
- The suite accent colour from Control Room is read as well, wherever the player uses its accent
- Nothing changes if Control Room is not installed

