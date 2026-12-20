package com.spotfix.android.data

import com.spotfix.android.model.RepairGuide
import com.spotfix.android.model.RepairIssue
import com.spotfix.android.model.RepairVideo

/**
 * Built-in v1.0 repair catalog. Issue #15 will add automatic photo diagnosis later.
 */
object RepairCatalog {

    val issues: List<RepairIssue> = listOf(
        RepairIssue(
            id = "drywall_hole",
            title = "Hole in drywall",
            summary = "Patch dents, doorknob holes, and larger wall damage.",
            category = "Walls",
            iconName = "home"
        ),
        RepairIssue(
            id = "leaky_pipe",
            title = "Leaky pipe",
            summary = "Stop drips at joints or along a supply or drain line.",
            category = "Plumbing",
            iconName = "water"
        ),
        RepairIssue(
            id = "leaky_faucet",
            title = "Leaky faucet",
            summary = "Fix a dripping spout or leaking faucet handle.",
            category = "Plumbing",
            iconName = "water"
        ),
        RepairIssue(
            id = "faucet_replacement",
            title = "Faucet replacement",
            summary = "Remove an old faucet and install a new one.",
            category = "Plumbing",
            iconName = "build"
        ),
        RepairIssue(
            id = "running_toilet",
            title = "Running toilet",
            summary = "Stop a toilet that keeps filling or hissing after a flush.",
            category = "Plumbing",
            iconName = "wc"
        ),
        RepairIssue(
            id = "broken_toilet",
            title = "Broken or wobbly toilet",
            summary = "Reset a rocking toilet or replace a damaged fixture.",
            category = "Plumbing",
            iconName = "wc"
        ),
        RepairIssue(
            id = "clogged_drain",
            title = "Clogged drain",
            summary = "Clear a slow or blocked sink, tub, or shower drain.",
            category = "Plumbing",
            iconName = "plumbing"
        ),
        RepairIssue(
            id = "outlet_switch",
            title = "Outlet or switch issue",
            summary = "Troubleshoot a dead outlet, warm plate, or faulty switch.",
            category = "Electrical",
            iconName = "electrical"
        )
    )

    private val guides: Map<String, RepairGuide> = listOf(
        drywallHoleGuide(),
        leakyPipeGuide(),
        leakyFaucetGuide(),
        faucetReplacementGuide(),
        runningToiletGuide(),
        brokenToiletGuide(),
        cloggedDrainGuide(),
        outletSwitchGuide()
    ).associateBy { it.issue.id }

    fun issueById(id: String): RepairIssue? = issues.find { it.id == id }

    fun guideById(id: String): RepairGuide? = guides[id]

    fun allGuides(): List<RepairGuide> = issues.mapNotNull { guides[it.id] }

    private fun drywallHoleGuide() = RepairGuide(
        issue = issues.first { it.id == "drywall_hole" },
        overview = "Small holes can be filled with spackle. Larger holes need a drywall patch, tape, and joint compound so the repair blends into the wall.",
        tools = listOf(
            "Utility knife",
            "Putty knife or drywall taping knife",
            "Sanding sponge (120–150 grit)",
            "Drill and drywall screws (for large holes)",
            "Dust mask and safety glasses"
        ),
        materials = listOf(
            "Spackle or lightweight joint compound",
            "Self-adhesive mesh patch or drywall scrap",
            "Paper or mesh drywall tape",
            "Primer and matching paint"
        ),
        steps = listOf(
            "Clear loose paper and crumbling gypsum around the hole with a utility knife.",
            "For holes smaller than a coin, fill with spackle, let it dry, then sand smooth.",
            "For medium holes, cover with a self-adhesive mesh patch and apply two thin coats of joint compound, feathering the edges.",
            "For large holes, cut a clean square, screw a wood or drywall backer behind the opening, and fit a matching drywall patch.",
            "Tape the seams, apply joint compound in thin layers, and sand between coats.",
            "Prime the repair, then paint to match the surrounding wall."
        ),
        safetyTips = listOf(
            "Wear a dust mask when sanding joint compound.",
            "Check for electrical wires or plumbing behind the wall before cutting a larger opening.",
            "If the drywall is wet, moldy, or sagging, find and fix the moisture source before patching."
        ),
        videos = listOf(
            RepairVideo("How to Patch a Drywall Hole | Ask This Old House", "PLGmTzEGSIY")
        ),
        youtubeSearchQuery = "how to patch a hole in drywall"
    )

    private fun leakyPipeGuide() = RepairGuide(
        issue = issues.first { it.id == "leaky_pipe" },
        overview = "Shut off the water first, dry the area, and identify whether the leak is at a fitting or in the pipe wall. Temporary patches buy time; a coupling or fitting replacement is the lasting repair.",
        tools = listOf(
            "Adjustable wrench or channel-lock pliers",
            "Pipe cutter or hacksaw",
            "Bucket and towels",
            "Flashlight",
            "Deburring tool or sandpaper"
        ),
        materials = listOf(
            "Pipe repair clamp, epoxy putty, or self-fusing silicone tape for a temporary stop",
            "Replacement coupling or push-fit fitting matched to the pipe material and size",
            "Replacement pipe section if a longer damaged area must be cut out",
            "Thread seal tape for threaded fittings"
        ),
        steps = listOf(
            "Shut off the nearest fixture valve or the home's main water supply and open a faucet to relieve pressure.",
            "Dry the pipe and watch to confirm the exact leak location.",
            "If the leak is at a threaded joint, tighten carefully or remake the joint with fresh seal tape.",
            "For a pinhole or split, apply a listed repair clamp or epoxy as a temporary measure.",
            "For a lasting repair, cut out the damaged section squarely, deburr the ends, and install a coupling or short replacement piece.",
            "Restore water slowly and check the repair for drips after several minutes."
        ),
        safetyTips = listOf(
            "Never repair a natural gas line yourself; leave the area and call the utility.",
            "Keep water away from nearby outlets and electrical panels.",
            "If the leak is inside a wall or ceiling and you cannot isolate it, call a plumber to limit water damage."
        ),
        videos = listOf(
            RepairVideo("How To Repair Leaky Pipes - Ace Hardware", "m3cfvLGiw8E"),
            RepairVideo("How To Repair a Leaking Pipe", "3jx2asgUaQY")
        ),
        youtubeSearchQuery = "how to repair a leaky pipe"
    )

    private fun leakyFaucetGuide() = RepairGuide(
        issue = issues.first { it.id == "leaky_faucet" },
        overview = "Most drips come from a worn washer, O-ring, or cartridge. Shut off the water, identify the faucet type, and replace the failed seal.",
        tools = listOf(
            "Screwdrivers",
            "Allen wrench set",
            "Adjustable wrench",
            "Needle-nose pliers",
            "Flashlight"
        ),
        materials = listOf(
            "Replacement cartridge, stem, washers, or O-rings matched to the faucet",
            "Plumber's grease",
            "Thread seal tape",
            "Clean rag to plug the drain"
        ),
        steps = listOf(
            "Turn off the hot and cold shutoff valves under the sink and open the faucet to drain remaining water.",
            "Plug the drain so small parts cannot fall in.",
            "Remove the handle and decorative cap to expose the cartridge or stem.",
            "Note the orientation of the old cartridge, then pull it out and compare it with the replacement.",
            "Replace worn washers, O-rings, or the full cartridge, and apply a thin coat of plumber's grease.",
            "Reassemble the faucet, turn the water back on slowly, and check for drips at the spout and handle."
        ),
        safetyTips = listOf(
            "Confirm both shutoff valves are closed before loosening faucet parts.",
            "Do not force a stuck handle; penetrating oil and a handle puller prevent broken trim.",
            "If the faucet body is cracked, replace the faucet instead of chasing the leak."
        ),
        videos = listOf(
            RepairVideo("How to Repair a Leaking Faucet | This Old House", "zMH61Yabdj0")
        ),
        youtubeSearchQuery = "how to fix a leaky faucet"
    )

    private fun faucetReplacementGuide() = RepairGuide(
        issue = issues.first { it.id == "faucet_replacement" },
        overview = "Replacing a faucet is a manageable DIY job if the shutoff valves work and the new faucet matches the sink hole layout.",
        tools = listOf(
            "Basin wrench",
            "Adjustable wrench",
            "Screwdriver",
            "Flashlight",
            "Bucket and towels"
        ),
        materials = listOf(
            "New faucet with supply lines if not included",
            "Plumber's putty or silicone for the base, per manufacturer instructions",
            "Thread seal tape",
            "Replacement shutoff valves if the old ones will not close fully"
        ),
        steps = listOf(
            "Turn off the hot and cold shutoff valves and open the faucet to relieve pressure.",
            "Disconnect the supply lines and use a basin wrench to remove the mounting nuts under the sink.",
            "Lift out the old faucet and clean the sink deck thoroughly.",
            "Install the new faucet with the gasket or sealant specified by the manufacturer.",
            "Tighten the mounting hardware, connect supply lines, and make sure hot is on the left.",
            "Turn the water on slowly, run both temperatures, and check every connection for leaks."
        ),
        safetyTips = listOf(
            "Support the faucet while loosening under-sink nuts so it does not twist the sink.",
            "If shutoff valves are frozen or leaking, replace them before installing the new faucet.",
            "Do not overtighten plastic supply-line nuts."
        ),
        videos = listOf(
            RepairVideo("How to Replace a Kitchen Sink and Faucet | Ask This Old House", "OvUuoY4veRA")
        ),
        youtubeSearchQuery = "how to replace a bathroom or kitchen faucet"
    )

    private fun runningToiletGuide() = RepairGuide(
        issue = issues.first { it.id == "running_toilet" },
        overview = "A running toilet is usually a worn flapper, a fill valve that does not shut off, or a water level set above the overflow tube.",
        tools = listOf(
            "Sponge and towel",
            "Adjustable pliers",
            "Scissors for trimming a flapper chain"
        ),
        materials = listOf(
            "Replacement flapper matched to the flush valve",
            "Replacement fill valve if the tank keeps refilling",
            "Optional complete toilet repair kit"
        ),
        steps = listOf(
            "Remove the tank lid and watch a flush cycle to see whether water is spilling into the overflow tube or leaking past the flapper.",
            "Turn off the shutoff valve behind the toilet and flush to empty the tank.",
            "If the flapper is warped or stiff, unhook the chain and replace the flapper.",
            "Set the chain so it has a little slack and the flapper can seal fully.",
            "If the tank keeps filling, adjust or replace the fill valve so the water stops about 1 inch below the overflow tube.",
            "Turn the water back on, flush several times, and confirm the tank fills and then stays silent."
        ),
        safetyTips = listOf(
            "The tank lid is ceramic and breaks easily; set it on a towel.",
            "Do not overtighten plastic fill-valve nuts.",
            "If water is leaking onto the floor from the tank bolts or supply line, shut the valve and dry the area immediately."
        ),
        videos = listOf(
            RepairVideo("How to Repair Toilet Tank Components | Ask This Old House", "7ePc9cz__FM")
        ),
        youtubeSearchQuery = "how to fix a running toilet"
    )

    private fun brokenToiletGuide() = RepairGuide(
        issue = issues.first { it.id == "broken_toilet" },
        overview = "A rocking toilet often needs new closet bolts and a fresh wax ring. A cracked bowl or tank should be replaced.",
        tools = listOf(
            "Adjustable wrench",
            "Putty knife",
            "Bucket and sponge",
            "Gloves"
        ),
        materials = listOf(
            "New wax ring or wax-free toilet seal",
            "Closet bolts and bolt caps",
            "Replacement toilet if the bowl or tank is cracked",
            "New supply line"
        ),
        steps = listOf(
            "If the toilet rocks, remove the bolt caps and check whether the closet bolts are loose or the flange is damaged.",
            "To reset the toilet, shut off water, flush, sponge out remaining water, and disconnect the supply line.",
            "Remove the closet nuts, lift the toilet straight up, and scrape off the old wax ring.",
            "Inspect the closet flange. Repair or replace a broken flange before reinstalling.",
            "Set a new wax ring, lower the toilet evenly onto the bolts, and tighten the nuts in small alternating turns.",
            "Reconnect the supply, turn the water on, flush, and confirm the base stays dry and stable."
        ),
        safetyTips = listOf(
            "Toilets are heavy; lift with your legs and get help if needed.",
            "Do not overtighten closet nuts or the porcelain can crack.",
            "Wear gloves and wash hands after handling the old wax ring and flange."
        ),
        videos = listOf(
            RepairVideo("How to Fix a Wobbly Toilet and Stuck Faucet Handle | Ask This Old House", "0hibhtkDDKw"),
            RepairVideo("How to Install a New Toilet | Ask This Old House", "wM-6bgV7G5s")
        ),
        youtubeSearchQuery = "how to fix a wobbly toilet or replace a toilet"
    )

    private fun cloggedDrainGuide() = RepairGuide(
        issue = issues.first { it.id == "clogged_drain" },
        overview = "Start with the least invasive method: a plunger, then a drain snake. Avoid mixing chemical drain cleaners with other products.",
        tools = listOf(
            "Cup plunger or flange plunger",
            "Drain snake or zip drain cleaner",
            "Bucket",
            "Channel-lock pliers",
            "Gloves and eye protection"
        ),
        materials = listOf(
            "Old towels",
            "Baking soda and vinegar only as a mild follow-up rinse, not as a primary clog remover",
            "Replacement P-trap washer if the trap is removed"
        ),
        steps = listOf(
            "Remove standing water if needed and plug the overflow opening on a sink so the plunger can build pressure.",
            "Plunge with a tight seal using firm pull strokes rather than only pushing down.",
            "If plunging fails, feed a drain snake into the drain and retrieve hair or debris.",
            "For a sink that is still blocked, place a bucket under the P-trap, remove the trap, and clear the clog by hand.",
            "Reassemble the trap, run hot water, and check for leaks at the slip nuts.",
            "If multiple fixtures drain slowly, the blockage may be in the main line and needs a plumber."
        ),
        safetyTips = listOf(
            "Wear gloves and eye protection when opening a trap.",
            "Do not use a chemical drain cleaner after plunging or snaking; splash-back can cause burns.",
            "Never mix drain chemicals."
        ),
        videos = listOf(
            RepairVideo("How to Unclog Any Drain | Ask This Old House", "LpDLynrXln8")
        ),
        youtubeSearchQuery = "how to unclog a sink or shower drain"
    )

    private fun outletSwitchGuide() = RepairGuide(
        issue = issues.first { it.id == "outlet_switch" },
        overview = "Start with the breaker and a simple reset. Replace a worn outlet or switch only after the power is confirmed off. Call an electrician for burning smells, scorch marks, or aluminum wiring.",
        tools = listOf(
            "Non-contact voltage tester",
            "Screwdrivers",
            "Needle-nose pliers",
            "Wire strippers",
            "Flashlight"
        ),
        materials = listOf(
            "Replacement outlet or switch rated for the circuit",
            "Wire nuts if splices must be remade",
            "Electrical tape"
        ),
        steps = listOf(
            "Check whether a GFCI outlet nearby has tripped and press Reset.",
            "If the circuit is dead, reset the matching breaker fully off and then on.",
            "Before opening a device, turn the breaker off and verify with a voltage tester that the outlet or switch is dead.",
            "Remove the cover plate and inspect for loose, scorched, or back-stabbed wires.",
            "If the device is worn, photograph the wiring, disconnect it, and connect the new device with the same wire positions: hot, neutral, and ground.",
            "Restore power and test the outlet or switch. If it still fails, stop and call a licensed electrician."
        ),
        safetyTips = listOf(
            "Never work on an outlet or switch until a tester confirms the power is off.",
            "If you smell burning, see scorch marks, or the plate is hot, leave the breaker off and call an electrician.",
            "Kitchens, baths, garages, and outdoor circuits need GFCI protection."
        ),
        videos = listOf(
            RepairVideo("How to Diagnose and Repair Three-Way Switch Problems | Ask This Old House", "LozeRVU7YKU")
        ),
        youtubeSearchQuery = "how to replace a light switch or electrical outlet safely"
    )
}
