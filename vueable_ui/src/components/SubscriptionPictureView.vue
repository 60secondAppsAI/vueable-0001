<template> 


    <div>
        <div class="row card-container">
            <div class="col subscription-card" v-for="subscription in subscriptions" :key="subscription.subscriptionId">
                <div class="subscription-info">
                
                         <div class="subscription-image">
                            <img :src="require('@/assets/a01.png')" alt="Subscription image" class="subscription-img" />
                        </div>

        		<div class="subscription-name"><a :href="'#subscription/' +  subscription.subscriptionId"  target="_blank" class="subscription-link">{{ subscription.plan }}</a></div>
		  	        		<div class="subscription-detail">{{ subscription.startDate }}</div>
	        		<div class="subscription-detail">{{ subscription.endDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        subscriptions: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.subscription-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.subscription-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.subscription-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.subscription-info {
    margin-top: 0px;
}

.subscription-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.subscription-details p {
    margin-top: 0px;
    text-align: left;
}

.subscription-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.subscription-image {
	height: 200px;

}

.subscription-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
