# Authentication Navigation

## Summary

This is the general flow between fragments in the signing-in/signing-out
processes.

## Activity

There is a single activity `MainActivity`, written which may be in Java or Kotlin. It simply acts as a navigation/fragment host and viewmodel owner.

## Fragments

- `LoginFragment`
    
    This fragment contains a single button, which the user may click to start the sign-in process.

- `ChatFragment`

     This fragment will eventually contain a `RecyclerView for displaying messages, and a `Spinner` for choosing a channel.


## Navigation

Navigation uses a `navigation` resource named `nav_graph`, and references the above fragments. The starting destination is `ChatFragment`; however, that fragment, on detecting a `null` current user (from the `UserViewModel`) navigates, via an `action`, back to `LoginFragment` immediately.

On successful sign-in, a navigation action is taken by the `LoginFragment`, navigating to the `ChatFragment`.   

Navigating between the two fragments (i.e., between the signed-in and signed-out states) also clears the fragment stack.

Signing-out is done via a "Sign out" option in the overflow area of the action bar.

### Naming

- The `<fragment>` element for any fragment in the navigation graph has an `android:id` value derived from the fragment class name-for example, the ID for `ChatFragment` is `chat_fragment`.

- The `action:id` for any `<action>` element is derived from the destination, with a prefix of `show`-for example, an `action` navigating from `ChatFragment` to `LoginFragment` has the `android:id` of `show_login_fragment`.

## General

- View binding is used in all UI controller classes.

- All UI controller classes include the `@AndroidEntryPoint` Hilt annotation.